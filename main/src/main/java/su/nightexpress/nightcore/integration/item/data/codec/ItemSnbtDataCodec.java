package su.nightexpress.nightcore.integration.item.data.codec;

import org.bukkit.inventory.ItemStack;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;
import su.nightexpress.nightcore.configuration.codec.ConfigCodecs;
import su.nightexpress.nightcore.configuration.exception.CodecReadException;
import su.nightexpress.nightcore.integration.item.data.ItemSnbtData;
import su.nightexpress.nightcore.util.ItemTag;

@NullMarked
public class ItemSnbtDataCodec implements ConfigCodec<ItemSnbtData> {

    public static final ItemSnbtDataCodec INSTANCE = new ItemSnbtDataCodec();

    @Override
    public ItemSnbtData read(FileConfig config, String path) throws CodecReadException {
        if (config.contains(path + ".Data")) {
            ItemTag oldTag = config.get(path + ".Data", ItemTag.class);
            config.set(path + ".snbt", oldTag);
            config.remove(path + ".Data");
        }

        ItemTag tag = config.get(path + ".snbt", ItemTag.class);
        if (tag == null) {
            throw new CodecReadException("Missing SNBT tag at path: " + path + ".snbt");
        }

        if (!config.contains(path + ".amount")) {
            ItemStack stack = tag.getItemStack();
            config.set(path + ".amount", stack == null ? 1 : stack.getAmount());
        }

        int amount = config.getOrSet(path + ".amount", ConfigCodecs.INT, 1);

        return new ItemSnbtData(tag, amount);
    }

    @Override
    public void write(FileConfig config, String path, ItemSnbtData value) {
        config.set(path + ".snbt", value.tag());
        config.set(path + ".amount", value.amount());
    }
}
