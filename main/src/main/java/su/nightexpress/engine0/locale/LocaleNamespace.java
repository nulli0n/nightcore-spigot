package su.nightexpress.engine0.locale;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.nightcore.configuration.codec.ConfigCodec;

@NullMarked
public class LocaleNamespace {

    private static final String PATH_SEPARATOR = ".";

    private final List<LocaleKey<?>> keys;
    private final String             prefix;
    private final String             fileName;

    public LocaleNamespace(String prefix) {
        this(prefix, LocaleFiles.MESSAGES);
    }

    public LocaleNamespace(String prefix, String fileName) {
        this.keys = new ArrayList<>();
        this.prefix = prefix;
        this.fileName = fileName;
    }

    public List<LocaleKey<?>> getKeys() {
        return Collections.unmodifiableList(this.keys);
    }

    public String buildFullPath(String path) {
        return this.prefix.isBlank() ? path : this.prefix + PATH_SEPARATOR + path;
    }

    public LocaleNamespace sub(String subPrefix) {
        String newPrefix = this.buildFullPath(subPrefix);
        return new LocaleNamespace(newPrefix, this.fileName);
    }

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
}
