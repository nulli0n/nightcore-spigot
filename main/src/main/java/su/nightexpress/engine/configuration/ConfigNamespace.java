package su.nightexpress.engine.configuration;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.nightcore.configuration.codec.ConfigCodec;

@NullMarked
public final class ConfigNamespace {

    private static final String PATH_SEPARATOR = ".";

    private final String                prefix;
    private final List<ConfigKey<?>>    keys     = new ArrayList<>();
    private final List<ConfigNamespace> children = new ArrayList<>();

    private ConfigNamespace(String prefix) {
        this.prefix = prefix;
    }

    public static ConfigNamespace root(String prefix) {
        return new ConfigNamespace(prefix);
    }

    public String buildFullPath(String path) {
        if (path.isBlank()) throw new IllegalArgumentException("Path cannot be blank");

        return this.prefix.isBlank() ? path : this.prefix + PATH_SEPARATOR + path;
    }

    public ConfigNamespace child(String subPath) {
        String fullPrefix = this.buildFullPath(subPath);
        ConfigNamespace child = new ConfigNamespace(fullPrefix);
        this.children.add(child);
        return child;
    }

    public <T> ConfigKey<T> key(String relativePath, ConfigCodec<T> codec, T defaultValue, String... comments) {
        String fullPath = this.buildFullPath(relativePath);
        List<String> cleanComments = Arrays.stream(comments).filter(Predicate.not(String::isBlank)).toList();
        ConfigKey<T> key = new ConfigKey<>(fullPath, codec, defaultValue, cleanComments);
        this.keys.add(key);
        return key;
    }

    /** Collects all keys from this namespace and its child namespaces in declaration order. */
    public List<ConfigKey<?>> collectAllKeys() {
        List<ConfigKey<?>> result = new ArrayList<>(this.keys);
        for (ConfigNamespace child : this.children) {
            result.addAll(child.collectAllKeys());
        }
        return List.copyOf(result);
    }
}