package su.nightexpress.nightcore.configuration.codec.core;

import org.bukkit.Material;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.bukkit.itemstack.ItemStackDefinition;
import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;
import su.nightexpress.nightcore.configuration.codec.ConfigCodecs;
import su.nightexpress.nightcore.configuration.exception.CodecReadException;

@NullMarked
public class ItemStackDefinitionCodec implements ConfigCodec<ItemStackDefinition> {

    public static final ItemStackDefinitionCodec INSTANCE = new ItemStackDefinitionCodec();

    @Override
    public ItemStackDefinition read(FileConfig config, String path) throws CodecReadException {
        Material material = config.getOrSet(path + ".material", ConfigCodecs.MATERIAL, Material.STONE);
        int amount = config.getOrSet(path + ".amount", ConfigCodecs.INT, 1);

        return new ItemStackDefinition(material, amount);
    }

    @Override
    public void write(FileConfig config, String path, ItemStackDefinition value) {
        config.set(path + ".material", ConfigCodecs.MATERIAL, value.getMaterial());
        config.set(path + ".amount", ConfigCodecs.INT, value.getAmount());
    }
}
