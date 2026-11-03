package su.nightexpress.nightcore.integration.item.data.codec;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;
import su.nightexpress.nightcore.configuration.codec.ConfigCodecs;
import su.nightexpress.nightcore.configuration.exception.CodecReadException;
import su.nightexpress.nightcore.integration.item.data.ItemIdData;

@NullMarked
public class ItemIdDataCodec implements ConfigCodec<ItemIdData> {

    public static final ItemIdDataCodec INSTANCE = new ItemIdDataCodec();

    @Override
    public ItemIdData read(FileConfig config, String path) throws CodecReadException {
        if (config.contains(path + ".Data")) {
            String oldId = config.get(path + ".Data.ID", ConfigCodecs.STRING);
            int oldAmount = config.getOrSet(path + ".Data.Amount", ConfigCodecs.INT, 1);

            config.set(path + ".item_id", ConfigCodecs.STRING, oldId);
            config.set(path + ".amount", ConfigCodecs.INT, oldAmount);
            config.remove(path + ".Data");
        }

        String id = config.get(path + ".item_id", ConfigCodecs.STRING);
        if (id == null) {
            throw new CodecReadException("Item ID is missing at path: " + path);
        }

        int amount = config.getOrSet(path + ".amount", ConfigCodecs.INT, 1);

        return new ItemIdData(id, amount);
    }

    @Override
    public void write(FileConfig config, String path, ItemIdData value) {
        config.set(path + ".item_id", ConfigCodecs.STRING, value.itemId());
        config.set(path + ".amount", ConfigCodecs.INT, value.amount());
    }
}
