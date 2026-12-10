package su.nightexpress.engine.permission;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.id.Identifiable;
import su.nightexpress.engine.id.Identifier;
import su.nightexpress.engine.service.PluginAPI;


@NullMarked
public final class PermissionRegistry implements PluginAPI, PermissionResolver {

    private final String rootPrefix;

    private final Map<PermissionScope<?>, ScopeBinding<?>> scopes          = new HashMap<>();
    private final List<PermissionNamespace>                unscopedEntries = new ArrayList<>();
    private final List<ScopedEntry<?>>                     scopedEntries   = new ArrayList<>();

    // Flattened and precomputed permission tables for O(1) access at runtime without string manipulation
    private final Map<PermissionKey, PermissionNode>                                           bakedUnscoped = new IdentityHashMap<>();
    private final Map<PermissionScope<?>, Map<PermissionKey, Map<Identifier, PermissionNode>>> bakedScoped   = new HashMap<>();

    private boolean locked;

    private record ScopeBinding<S>(Supplier<Collection<S>> valuesSupplier,
                                   Function<S, Identifier> idExtractor,
                                   Function<S, String> segmentExtractor) {
    }

    private record ScopedEntry<S>(PermissionScope<S> scope,
                                  PermissionNamespace namespace,
                                  Predicate<S> filter) {
    }

    public PermissionRegistry(String rootPrefix) {
        this.rootPrefix = PermissionNamespace.normalize(rootPrefix);
    }

    public <S extends Identifiable> void registerScope(PermissionScope<S> scope,
                                                       Supplier<Collection<S>> valuesSupplier) {
        this.registerScope(scope, valuesSupplier, Identifiable::id);
    }

    public <S> void registerScope(PermissionScope<S> scope,
                                  Supplier<Collection<S>> valuesSupplier,
                                  Function<S, Identifier> idExtractor) {
        this.registerScope(scope, valuesSupplier, idExtractor, value -> idExtractor.apply(value).value());
    }

    public <S> void registerScope(PermissionScope<S> scope,
                                  Supplier<Collection<S>> valuesSupplier,
                                  Function<S, Identifier> idExtractor,
                                  Function<S, String> segmentExtractor) {
        this.ensureUnlocked();
        ScopeBinding<S> binding = new ScopeBinding<>(valuesSupplier, idExtractor, segmentExtractor);
        if (this.scopes.putIfAbsent(scope, binding) != null) {
            throw new IllegalStateException("Duplicate PermissionScope: " + scope.id());
        }
    }

    public void register(PermissionNamespace namespace) {
        this.ensureUnlocked();
        namespace.freezeAndCollect();
        this.unscopedEntries.add(namespace);
    }

    public <S> void register(PermissionScope<S> scope, PermissionNamespace namespace) {
        this.register(scope, namespace, ignored -> true);
    }

    public <S> void register(PermissionScope<S> scope,
                             PermissionNamespace namespace,
                             Predicate<S> filter) {
        this.ensureUnlocked();
        namespace.freezeAndCollect();
        this.scopedEntries.add(new ScopedEntry<>(scope, namespace, filter));
    }

    public List<PermissionNode> bake() {
        this.ensureUnlocked();
        this.locked = true;

        Set<String> seenNodes = new HashSet<>();
        List<PermissionNode> allNodes = new ArrayList<>();
        Map<String, Map<String, Boolean>> wildcards = new LinkedHashMap<>();

        // Global (unscoped) leaves
        for (PermissionNamespace namespace : this.unscopedEntries) {
            for (PermissionKey key : namespace.freezeAndCollect()) {
                String fullNode = PermissionNamespace.joinPath(this.rootPrefix, key.relativePath());
                this.assertUnique(seenNodes, fullNode);

                PermissionNode node = this.createLeaf(fullNode, key, wildcards);
                this.bakedUnscoped.put(key, node);
                allNodes.add(node);
            }
        }

        // Scoped leaves
        for (ScopedEntry<?> entry : this.scopedEntries) {
            this.bakeScoped(entry, seenNodes, allNodes, wildcards);
        }

        // Wildcard-parents in topological order (deepest -> root <root>.*)
        List<String> wildcardNames = new ArrayList<>(wildcards.keySet());
        wildcardNames.sort(Comparator.comparingInt(String::length).reversed());
        for (String wildcardName : wildcardNames) {
            allNodes.add(PermissionNode.wildcard(wildcardName, wildcards.get(wildcardName)));
        }

        return List.copyOf(allNodes);
    }

    public void unbake() {
        this.bakedUnscoped.clear();
        this.bakedScoped.clear();
        this.locked = false;
    }

    @Override
    public PermissionNode resolve(PermissionKey key) {
        this.ensureLocked();
        PermissionNode node = this.bakedUnscoped.get(key);
        if (node == null) {
            throw new IllegalStateException("Unscoped PermissionKey is not registered: " + key.relativePath());
        }
        return node;
    }

    @Override
    @SuppressWarnings("unchecked")
    public <S> PermissionNode resolve(PermissionScope<S> scope, S scopeValue, PermissionKey key) {
        this.ensureLocked();
        ScopeBinding<S> binding = (ScopeBinding<S>) this.scopes.get(scope);
        if (binding == null) {
            throw new IllegalStateException("Unregistered PermissionScope: " + scope.id());
        }
        return this.resolveById(scope, binding.idExtractor().apply(scopeValue), key);
    }

    @Override
    public PermissionNode resolveById(PermissionScope<?> scope, Identifier scopeId, PermissionKey key) {
        this.ensureLocked();
        Map<PermissionKey, Map<Identifier, PermissionNode>> scopeTable = this.bakedScoped.get(scope);
        Map<Identifier, PermissionNode> byId = scopeTable != null ? scopeTable.get(key) : null;
        PermissionNode node = byId != null ? byId.get(scopeId) : null;

        if (node == null) {
            throw new IllegalStateException(
                "PermissionKey '%s' is not registered for scope '%s' and id '%s'"
                    .formatted(key.relativePath(), scope.id(), scopeId.value())
            );
        }
        return node;
    }

    @SuppressWarnings("unchecked")
    private <S> void bakeScoped(ScopedEntry<S> entry,
                                Set<String> seenNodes,
                                List<PermissionNode> allNodes,
                                Map<String, Map<String, Boolean>> wildcards) {
        ScopeBinding<S> binding = (ScopeBinding<S>) this.scopes.get(entry.scope());
        if (binding == null) {
            throw new IllegalStateException("No provider registered for PermissionScope: " + entry.scope().id());
        }

        List<PermissionKey> keys = entry.namespace().freezeAndCollect();
        Map<PermissionKey, Map<Identifier, PermissionNode>> scopeTable = this.bakedScoped.computeIfAbsent(entry.scope(),
            ignored -> new IdentityHashMap<>());

        for (S scopeValue : binding.valuesSupplier().get()) {
            if (!entry.filter().test(scopeValue)) continue;

            Identifier scopeId = binding.idExtractor().apply(scopeValue);
            String segment = PermissionNamespace.normalize(binding.segmentExtractor().apply(scopeValue));
            if (segment.isEmpty()) {
                throw new IllegalStateException(
                    "Empty permission segment for id '%s' in scope '%s'".formatted(scopeId.value(), entry.scope().id())
                );
            }

            for (PermissionKey key : keys) {
                String fullNode = PermissionNamespace.joinPath(this.rootPrefix, segment, key.relativePath());
                this.assertUnique(seenNodes, fullNode);

                PermissionNode node = this.createLeaf(fullNode, key, wildcards);
                scopeTable.computeIfAbsent(key, ignored -> new HashMap<>()).put(scopeId, node);
                allNodes.add(node);
            }
        }
    }

    private PermissionNode createLeaf(String fullNode,
                                      PermissionKey key,
                                      Map<String, Map<String, Boolean>> wildcards) {
        String childNode = fullNode;
        int dot = fullNode.lastIndexOf('.');
        while (dot > 0) {
            String parentPrefix = fullNode.substring(0, dot);
            String wildcardNode = parentPrefix + ".*";
            wildcards.computeIfAbsent(wildcardNode, ignored -> new LinkedHashMap<>())
                .put(childNode, Boolean.TRUE);
            childNode = wildcardNode;
            dot = parentPrefix.lastIndexOf('.');
        }

        return PermissionNode.leaf(fullNode, key.defaultValue(), key.description());
    }

    private void assertUnique(Set<String> seenNodes, String fullNode) {
        if (!seenNodes.add(fullNode)) {
            throw new IllegalStateException("Duplicate permission node: " + fullNode);
        }
    }

    private void ensureUnlocked() {
        if (this.locked) throw new IllegalStateException("PermissionRegistry is already locked");
    }

    private void ensureLocked() {
        if (!this.locked) throw new IllegalStateException("PermissionRegistry has not been baked yet");
    }
}