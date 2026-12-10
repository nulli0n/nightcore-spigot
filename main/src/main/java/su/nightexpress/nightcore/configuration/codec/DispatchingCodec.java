package su.nightexpress.nightcore.configuration.codec;

import java.util.List;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.configuration.exception.CodecReadException;

@NullMarked
public final class DispatchingCodec<T> implements ConfigCodec<T> {

    private final List<PolymorphicCodecEntry<T>> entries;

    public DispatchingCodec(List<PolymorphicCodecEntry<T>> entries) {
        this.entries = List.copyOf(entries);
    }

    @Override
    public T read(FileConfig config, String path) throws CodecReadException {
        for (PolymorphicCodecEntry<T> entry : entries) {
            if (entry.canRead(config, path)) {
                return entry.getCodec().read(config, path);
            }
        }
        throw new CodecReadException("No matching codec found for polymorphic section at path: " + path);
    }

    @Override
    public void write(FileConfig config, String path, @NonNull T value) {
        for (PolymorphicCodecEntry<T> entry : entries) {
            if (entry.canWrite(value)) {
                config.remove(path);
                entry.writeCast(config, path, value);
                return;
            }
        }
        throw new IllegalArgumentException("No registered codec supports writing type: " + value.getClass().getName());
    }
}