package su.nightexpress.engine.permission;

import java.util.ArrayList;
import java.util.List;

import org.bukkit.permissions.PermissionDefault;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.nightcore.util.LowerCase;

@NullMarked
public final class PermissionNamespace {

    private final String                    prefix;
    private final List<PermissionNamespace> children;
    private final List<PermissionKey>       keys;

    private boolean frozen;

    private PermissionNamespace(String prefix) {
        this.prefix = normalize(prefix);
        this.children = new ArrayList<>();
        this.keys = new ArrayList<>();
    }

    /**
     * Creates an empty root namespace for scoped modules (path starts directly with command.editor).
     * 
     * @return A new PermissionNamespace instance representing the root namespace.
     */
    public static PermissionNamespace root() {
        return new PermissionNamespace("");
    }

    /**
     * Creates a fixed domain namespace for core and standalone modules (e.g., "core").
     * 
     * @param domain The fixed domain name for the namespace.
     * @return A new PermissionNamespace instance representing the specified domain.
     */
    public static PermissionNamespace of(String domain) {
        if (domain.isBlank()) throw new IllegalArgumentException("Domain cannot be blank");

        return new PermissionNamespace(domain);
    }

    /**
     * Creates a child namespace under the current namespace with the specified segment.
     * 
     * @param segment The segment name for the child namespace.
     * @return A new PermissionNamespace instance representing the child namespace.
     */
    public PermissionNamespace child(String segment) {
        this.ensureNotFrozen();
        PermissionNamespace child = new PermissionNamespace(joinPath(this.prefix, segment));
        this.children.add(child);
        return child;
    }

    /**
     * Creates a permission key under the current namespace with the specified name.
     * 
     * @param name The name of the permission key.
     * @return A new PermissionKey instance representing the permission key.
     */
    public PermissionKey key(String name) {
        return this.key(name, PermissionDefault.OP, "");
    }

    /**
     * Creates a permission key under the current namespace with the specified name, default value, and description.
     * 
     * @param name         The name of the permission key.
     * @param defaultValue The default permission value.
     * @param description  The description of the permission key.
     * @return A new PermissionKey instance representing the permission key.
     */
    public PermissionKey key(String name, PermissionDefault defaultValue, String description) {
        this.ensureNotFrozen();
        PermissionKey key = new PermissionKey(joinPath(this.prefix, name), defaultValue, description);
        this.keys.add(key);
        return key;
    }

    /**
     * Freezes the current namespace and collects all permission keys from this namespace and its children.
     * 
     * @return A list of all PermissionKey instances under this namespace.
     */
    List<PermissionKey> freezeAndCollect() {
        List<PermissionKey> result = new ArrayList<>();
        this.collectInto(result);
        return result;
    }

    /**
     * Recursively collects all permission keys from this namespace and its children into the specified target list.
     * Marks the current namespace as frozen to prevent further modifications.
     *
     * @param target The list to collect permission keys into.
     */
    private void collectInto(List<PermissionKey> target) {
        this.frozen = true;
        target.addAll(this.keys);
        for (PermissionNamespace child : this.children) {
            child.collectInto(target);
        }
    }

    /**
     * Ensures that the current namespace is not frozen.
     * Throws an IllegalStateException if the namespace has already been frozen.
     */
    private void ensureNotFrozen() {
        if (this.frozen) {
            throw new IllegalStateException("PermissionNamespace is frozen after registration");
        }
    }

    /**
     * Joins multiple parts of a permission path into a single normalized string.
     * Empty parts are ignored, and non-empty parts are separated by dots.
     *
     * @param parts The parts of the permission path to join.
     * @return The joined and normalized permission path.
     */
    static String joinPath(String... parts) {
        StringBuilder sb = new StringBuilder();

        for (String part : parts) {
            String clean = normalize(part);
            if (clean.isEmpty()) continue;
            if (!sb.isEmpty()) sb.append('.');
            sb.append(clean);
        }

        return sb.toString();
    }

    /**
     * Normalizes a single segment of a permission path by converting it to lowercase.
     *
     * @param segment The segment of the permission path to normalize.
     * @return The normalized segment.
     */
    static String normalize(String segment) {
        return LowerCase.internal(segment);
    }
}