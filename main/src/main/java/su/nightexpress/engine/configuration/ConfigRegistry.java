package su.nightexpress.engine.configuration;

import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.jspecify.annotations.NullMarked;

@NullMarked
public final class ConfigRegistry implements ConfigView {

    private final Map<String, ConfigKey<?>>    keysByPath = new LinkedHashMap<>();
    private volatile Map<ConfigKey<?>, Object> values     = Map.of();

    public void registerKeys(Collection<ConfigKey<?>> keys) {
        // Check for duplicate keys before modifying the registry to ensure atomicity
        for (ConfigKey<?> key : keys) {
            if (this.keysByPath.containsKey(key.fullPath())) {
                throw new IllegalStateException("Config key is already registered: " + key.fullPath());
            }
        }
        for (ConfigKey<?> key : keys) {
            this.keysByPath.put(key.fullPath(), key);
        }
    }

    public void mergeValues(Map<ConfigKey<?>, Object> delta) {
        Map<ConfigKey<?>, Object> updated = new HashMap<>(this.values.size() + delta.size());
        updated.putAll(this.values);
        updated.putAll(delta);
        this.values = Map.copyOf(updated);
    }

    public void replaceValues(Map<ConfigKey<?>, Object> fresh) {
        this.values = Map.copyOf(fresh);
    }

    public List<ConfigKey<?>> listRegisteredKeys() {
        return List.copyOf(this.keysByPath.values());
    }

    @SuppressWarnings("unchecked")
    @Override
    public <T> T get(ConfigKey<T> key) {
        Object value = this.values.get(key);
        if (value == null) {
            throw new IllegalStateException("Config key is not registered: " + key.fullPath());
        }
        return (T) value;
    }
}