package su.nightexpress.engine.configuration;

import java.util.List;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.nightcore.configuration.codec.ConfigCodec;

@NullMarked
public final class ConfigKey<T> {

    private final String         fullPath;
    private final ConfigCodec<T> codec;
    private final T              defaultValue;
    private final List<String>   comments;

    ConfigKey(String fullPath, ConfigCodec<T> codec, T defaultValue, List<String> comments) {
        this.fullPath = fullPath;
        this.codec = codec;
        this.defaultValue = defaultValue;
        this.comments = List.copyOf(comments);
    }

    public String fullPath() {
        return this.fullPath;
    }

    public ConfigCodec<T> codec() {
        return this.codec;
    }

    public T defaultValue() {
        return this.defaultValue;
    }

    public List<String> comments() {
        return this.comments;
    }

    public boolean hasComments() {
        return !this.comments.isEmpty();
    }
}