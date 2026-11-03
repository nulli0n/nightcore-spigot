package su.nightexpress.nightcore.configuration.codec.core;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;
import su.nightexpress.nightcore.configuration.codec.ConfigCodecs;
import su.nightexpress.nightcore.configuration.exception.CodecReadException;
import su.nightexpress.nightcore.util.ItemTag;

@NullMarked
public class ItemTagCodec implements ConfigCodec<ItemTag> {

    public static final ItemTagCodec INSTANCE = new ItemTagCodec();

    @Override
    public ItemTag read(FileConfig config, String path) throws CodecReadException {
        if (config.contains(path + ".Value")) {
            String oldContent = config.get(path + ".Value", ConfigCodecs.STRING);
            int oldDataVersion = config.getOrSet(path + ".DataVersion", ConfigCodecs.INT, -1);
            config.set(path + ".content", oldContent);
            config.set(path + ".data_version", oldDataVersion);
            config.remove(path + ".Value");
            config.remove(path + ".DataVersion");
        }

        String content = config.get(path + ".content", ConfigCodecs.STRING);
        if (content == null || content.isBlank()) {
            throw new CodecReadException("ItemTag value is missing or blank at " + path + ".content");
        }

        int dataVersion = config.getOrSet(path + ".data_version", ConfigCodecs.INT, -1);

        return new ItemTag(content, dataVersion);
    }

    @Override
    public void write(FileConfig config, String path, ItemTag value) {
        config.set(path + ".content", value.getTag());
        config.set(path + ".data_version", value.getDataVersion());
    }
}
