package su.nightexpress.nightcore.configuration.codec;

import java.util.function.BiPredicate;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.nightcore.config.FileConfig;

@NullMarked
public final class RuleCodecEntry<T, S extends T> implements PolymorphicCodecEntry<T> {

    private final Class<S>                        targetType;
    private final BiPredicate<FileConfig, String> structureMatcher;
    private final ConfigCodec<S>                  codec;

    public RuleCodecEntry(Class<S> targetType,
                          BiPredicate<FileConfig, String> structureMatcher,
                          ConfigCodec<S> codec) {
        this.targetType = targetType;
        this.structureMatcher = structureMatcher;
        this.codec = codec;
    }

    @Override
    public boolean canRead(FileConfig config, String path) {
        return structureMatcher.test(config, path);
    }

    @Override
    public boolean canWrite(T value) {
        return targetType.isInstance(value);
    }

    @Override
    public ConfigCodec<? extends T> getCodec() {
        return codec;
    }

    @Override
    public void writeCast(FileConfig config, String path, T value) {
        codec.write(config, path, targetType.cast(value));
    }
}