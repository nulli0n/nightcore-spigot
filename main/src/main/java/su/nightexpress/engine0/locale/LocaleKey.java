package su.nightexpress.engine0.locale;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.nightcore.configuration.codec.ConfigCodec;

@NullMarked
public class LocaleKey<T> {

    private final String         path;
    private final T              defaultValue;
    private final ConfigCodec<T> codec;
    private final String         fileName;

    private T value;

    public LocaleKey(String path, T defaultValue, ConfigCodec<T> codec, String fileName) {
        this.path = path;
        this.defaultValue = defaultValue;
        this.codec = codec;
        this.fileName = fileName;
        this.value = defaultValue;
    }

    public String getPath() {
        return path;
    }

    public ConfigCodec<T> getCodec() {
        return codec;
    }

    public @NonNull T getDefaultValue() {
        return defaultValue;
    }

    public @NonNull T getValue() {
        return value;
    }

    public @NonNull T get() {
        return this.value;
    }

    public void setValue(@NonNull T value) {
        this.value = value;
    }

    public String getFileName() {
        return fileName;
    }
}
