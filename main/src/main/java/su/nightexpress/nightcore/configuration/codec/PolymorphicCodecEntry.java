package su.nightexpress.nightcore.configuration.codec;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.nightcore.config.FileConfig;

@NullMarked
public interface PolymorphicCodecEntry<T> {

    /**
     * Checks whether the configuration section at the specified path can be read by this codec.
     * 
     * @param config the configuration file to check
     * @param path   the path within the configuration to check
     * @return true if the section at the specified path can be read by this codec, false otherwise
     */
    boolean canRead(FileConfig config, String path);

    /**
     * Checks whether this codec can write the given value.
     * 
     * @param value the value to check for write support
     * @return true if this codec can write the given value, false otherwise
     */
    boolean canWrite(T value);

    /**
     * Returns the target codec responsible for reading and writing this type.
     * This codec should be capable of handling all operations for the type represented by this entry.
     * 
     * @return the codec capable of handling this type
     */
    ConfigCodec<? extends T> getCodec();

    /**
     * Writes the given value to the specified path in the configuration, performing any necessary type casting.
     * 
     * @param config the configuration file to write to
     * @param path   the path within the configuration to write to
     * @param value  the value to write
     */
    void writeCast(FileConfig config, String path, T value);
}