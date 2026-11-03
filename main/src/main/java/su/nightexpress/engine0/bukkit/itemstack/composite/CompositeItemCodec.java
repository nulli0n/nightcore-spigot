package su.nightexpress.engine0.bukkit.itemstack.composite;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.bukkit.itemstack.ItemStackTemplate;
import su.nightexpress.engine0.bukkit.itemstack.meta.TinyItemMeta;
import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;
import su.nightexpress.nightcore.configuration.exception.CodecReadException;

@NullMarked
public class CompositeItemCodec implements ConfigCodec<CompositeItem> {

    public static final CompositeItemCodec INSTANCE = new CompositeItemCodec();

    @Override
    public CompositeItem read(FileConfig config, String path) throws CodecReadException {
        ItemStackTemplate baseItem = config.get(path + ".base", ItemStackTemplate.class);
        if (baseItem == null) {
            throw new CodecReadException("Base item is missing at path: " + path + ".base");
        }

        TinyItemMeta itemMeta = config.get(path + ".extra", TinyItemMeta.class);

        return new CompositeItem(baseItem, itemMeta);
    }

    @Override
    public void write(FileConfig config, String path, CompositeItem value) {
        config.set(path + ".base", value.getBaseItem());
        config.set(path + ".extra", value.getMetaOverrides());
    }
}
