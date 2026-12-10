package su.nightexpress.engine.locale;

import java.util.ArrayList;
import java.util.List;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.nightcore.configuration.codec.ConfigCodec;

@NullMarked
public class LocaleNamespace {

    private static final String PATH_SEPARATOR = ".";

    private final String                prefix;
    private final String                fileName;
    private final List<LocaleKey<?>>    keys;
    private final List<LocaleNamespace> children;

    public LocaleNamespace(String prefix) {
        this(prefix, LocaleFiles.MESSAGES);
    }

    public LocaleNamespace(String prefix, String fileName) {
        this.keys = new ArrayList<>();
        this.prefix = prefix;
        this.fileName = fileName;
        this.children = new ArrayList<>();
    }

    @Deprecated
    public List<LocaleKey<?>> getKeys() {
        return this.collectAllKeys();
    }

    public String buildFullPath(String path) {
        if (path.isBlank()) throw new IllegalArgumentException("Path cannot be blank");

        return this.prefix.isBlank() ? path : this.prefix + PATH_SEPARATOR + path;
    }

    @Deprecated
    public LocaleNamespace sub(String subPrefix) {
        String newPrefix = this.buildFullPath(subPrefix);
        return new LocaleNamespace(newPrefix, this.fileName);
    }

    public LocaleNamespace childPath(String subPath) {
        String newPrefix = this.buildFullPath(subPath);
        LocaleNamespace child = new LocaleNamespace(newPrefix, this.fileName);
        this.children.add(child);
        return child;
    }

    public LocaleNamespace childFile(String newFileName) {
        LocaleNamespace child = new LocaleNamespace(this.prefix, newFileName);
        this.children.add(child);
        return child;
    }

    @Deprecated
    public LocaleNamespace inFile(String newFileName) {
        return new LocaleNamespace(this.prefix, newFileName);
    }

    public <T> LocaleKey<T> register(String path, LocaleDef<T> def) {
        return this.register(path, def.defaultValue(), def.codec());
    }

    public <T> LocaleKey<T> register(String path, T defaultValue, ConfigCodec<T> codec) {
        String fullPath = this.buildFullPath(path);
        LocaleKey<T> key = new LocaleKey<>(fullPath, defaultValue, codec, this.fileName);

        return this.register(key);
    }

    public <T> LocaleKey<T> register(LocaleKey<T> key) {
        this.keys.add(key);
        return key;
    }

    public List<LocaleKey<?>> collectAllKeys() {
        List<LocaleKey<?>> result = new ArrayList<>(this.keys);
        for (LocaleNamespace child : this.children) {
            result.addAll(child.collectAllKeys());
        }
        return List.copyOf(result);
    }
}
