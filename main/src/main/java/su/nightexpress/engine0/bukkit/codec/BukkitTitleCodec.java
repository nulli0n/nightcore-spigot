package su.nightexpress.engine0.bukkit.codec;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.bukkit.title.BukkitTitle;
import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;
import su.nightexpress.nightcore.configuration.codec.ConfigCodecs;
import su.nightexpress.nightcore.configuration.exception.CodecReadException;

@NullMarked
public class BukkitTitleCodec implements ConfigCodec<BukkitTitle> {

    public static final BukkitTitleCodec INSTANCE = new BukkitTitleCodec();

    @Override
    public BukkitTitle read(FileConfig config, String path) throws CodecReadException {
        String title = config.getOrSet(path + ".title", ConfigCodecs.STRING, "");
        String subtitle = config.getOrSet(path + ".subtitle", ConfigCodecs.STRING, "");
        BukkitTitle.Times times = new BukkitTitle.Times(
            config.getOrSet(path + ".times.fade_in", ConfigCodecs.INT, 10),
            config.getOrSet(path + ".times.stay", ConfigCodecs.INT, 70),
            config.getOrSet(path + ".times.fade_out", ConfigCodecs.INT, 20)
        );

        return new BukkitTitle(title, subtitle, times);
    }

    @Override
    public void write(FileConfig config, String path, BukkitTitle value) {
        config.set(path + ".title", ConfigCodecs.STRING, value.getTitle());
        config.set(path + ".subtitle", ConfigCodecs.STRING, value.getSubtitle());
        config.set(path + ".times.fade_in", ConfigCodecs.INT, value.getTimes().fadeIn());
        config.set(path + ".times.stay", ConfigCodecs.INT, value.getTimes().stay());
        config.set(path + ".times.fade_out", ConfigCodecs.INT, value.getTimes().fadeOut());
    }
}
