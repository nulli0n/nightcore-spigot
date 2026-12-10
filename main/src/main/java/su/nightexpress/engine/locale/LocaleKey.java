package su.nightexpress.engine.locale;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.nightcore.configuration.codec.ConfigCodec;

@NullMarked
public final class LocaleKey<T> {

    private final String         fullPath;
    private final T              defaultValue;
    private final ConfigCodec<T> codec;
    private final String         fileName;

    private T value;

    public LocaleKey(String fullPath, T defaultValue, ConfigCodec<T> codec, String fileName) {
        this.fullPath = fullPath;
        this.defaultValue = defaultValue;
        this.codec = codec;
        this.fileName = fileName;
        this.value = defaultValue;
    }

    public @NonNull T get() {
        return this.value();
    }

    public String fullPath() {
        return this.fullPath;
    }

    @Deprecated
    /**
     * @deprecated Use {@link #fullPath()} instead.
     */
    public String getPath() {
        return this.fullPath();
    }

    public ConfigCodec<T> codec() {
        return this.codec;
    }

    @Deprecated
    /**
     * @deprecated Use {@link #codec()} instead.
     */
    public ConfigCodec<T> getCodec() {
        return this.codec();
    }

    public @NonNull T defaultValue() {
        return this.defaultValue;
    }

    @Deprecated
    /**
     * @deprecated Use {@link #defaultValue()} instead.
     */
    public @NonNull T getDefaultValue() {
        return this.defaultValue();
    }

    public @NonNull T value() {
        return this.value;
    }

    @Deprecated
    /**
     * @deprecated Use {@link #value()} instead.
     */
    public @NonNull T getValue() {
        return this.value();
    }

    public void setValue(@NonNull T value) {
        this.value = value;
    }

    public String fileName() {
        return this.fileName;
    }

    @Deprecated
    /**
     * @deprecated Use {@link #fileName()} instead.
     */
    public String getFileName() {
        return this.fileName();
    }
}
