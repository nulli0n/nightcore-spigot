package su.nightexpress.engine0.quota.codec;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.configuration.exception.CodecReadException;

@NullMarked
public interface QuotaValueCodec<T extends Comparable<T>> {

    T read(FileConfig config, String path) throws CodecReadException;

    void write(FileConfig config, String path, @NonNull T value);
}
