package su.nightexpress.engine.locale;

import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.service.PluginAPI;

@NullMarked
public class LocaleRegistry implements LocaleView, PluginAPI {

    private final Map<String, LocaleKey<?>>    keysByPath = new LinkedHashMap<>();
    private volatile Map<LocaleKey<?>, Object> values     = Map.of();

    public void registerKeys(Collection<LocaleKey<?>> keys) {
        // Check for duplicate keys before modifying the registry to ensure atomicity
        for (LocaleKey<?> key : keys) {
            if (this.keysByPath.containsKey(key.fullPath())) {
                throw new IllegalStateException("Locale key is already registered: " + key.fullPath());
            }
        }
        for (LocaleKey<?> key : keys) {
            this.keysByPath.put(key.fullPath(), key);
        }
    }

    public void mergeValues(Map<LocaleKey<?>, Object> delta) {
        Map<LocaleKey<?>, Object> updated = new HashMap<>(this.values.size() + delta.size());
        updated.putAll(this.values);
        updated.putAll(delta);
        this.values = Map.copyOf(updated);
    }

    public void replaceValues(Map<LocaleKey<?>, Object> fresh) {
        this.values = Map.copyOf(fresh);
    }

    public List<LocaleKey<?>> getRegisteredKeys() {
        return List.copyOf(this.keysByPath.values());
    }

    public Map<String, List<LocaleKey<?>>> getRegisteredKeysByFileName() {
        return this.getRegisteredKeys().stream()
            .collect(Collectors.groupingBy(LocaleKey::fileName));
    }

    @SuppressWarnings("unchecked")
    public <T> T get(LocaleKey<T> key) {
        Object value = this.values.get(key);
        if (value == null) {
            throw new IllegalStateException("Locale key is not registered: " + key.fullPath());
        }
        return (T) value;
    }

    @Deprecated
    public void register(LocaleNamespace namespace) {
        this.registerKeys(namespace.getKeys());
    }

    @Deprecated(since = "2.17.0", forRemoval = true)
    public <T> void register(LocaleKey<T> key) {
        this.registerKeys(List.of(key));
    }

    @Deprecated(since = "2.17.0", forRemoval = true)
    public void registerAll(List<LocaleKey<?>> keys) {
        this.registerKeys(keys);
    }
}
