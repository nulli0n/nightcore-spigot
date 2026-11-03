package su.nightexpress.engine0.locale.codec;

import java.util.List;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.locale.type.LocalizedMenuItem;
import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;
import su.nightexpress.nightcore.configuration.codec.ConfigCodecs;
import su.nightexpress.nightcore.configuration.exception.CodecReadException;

@NullMarked
public class LocalizedMenuItemCodec implements ConfigCodec<LocalizedMenuItem> {

    public static final LocalizedMenuItemCodec INSTANCE = new LocalizedMenuItemCodec();

    @Override
    public LocalizedMenuItem read(FileConfig config, String path) throws CodecReadException {
        String name = config.getOrSet(path + ".name", ConfigCodecs.STRING, "Menu Item");
        List<String> lore = config.getOrSet(path + ".lore", ConfigCodecs.STRING_LIST, List.of());

        return new LocalizedMenuItem(name, lore);
    }

    @Override
    public void write(FileConfig config, String path, LocalizedMenuItem value) {
        config.set(path + ".name", value.name());
        config.set(path + ".lore", value.lore());
    }
}
