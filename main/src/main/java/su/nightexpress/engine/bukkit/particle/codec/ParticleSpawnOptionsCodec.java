package su.nightexpress.engine.bukkit.particle.codec;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.bukkit.particle.ParticleSpawnOptions;
import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;
import su.nightexpress.nightcore.configuration.codec.ConfigCodecs;
import su.nightexpress.nightcore.configuration.exception.CodecReadException;

@NullMarked
public final class ParticleSpawnOptionsCodec implements ConfigCodec<ParticleSpawnOptions> {

    public static final ParticleSpawnOptionsCodec INSTANCE = new ParticleSpawnOptionsCodec();

    private ParticleSpawnOptionsCodec() {
    }

    @Override
    public ParticleSpawnOptions read(FileConfig config, String path) throws CodecReadException {
        int count = config.getOrSet(path + ".count", ConfigCodecs.INT, 1);
        double offsetX = config.getOrSet(path + ".offsetX", ConfigCodecs.DOUBLE, 0D);
        double offsetY = config.getOrSet(path + ".offsetY", ConfigCodecs.DOUBLE, 0D);
        double offsetZ = config.getOrSet(path + ".offsetZ", ConfigCodecs.DOUBLE, 0D);
        double speed = config.getOrSet(path + ".speed", ConfigCodecs.DOUBLE, 0D);

        return new ParticleSpawnOptions(count, offsetX, offsetY, offsetZ, speed);
    }

    @Override
    public void write(FileConfig config, String path, ParticleSpawnOptions value) {
        config.set(path + ".count", ConfigCodecs.INT, value.count());
        config.set(path + ".offsetX", ConfigCodecs.DOUBLE, value.offsetX());
        config.set(path + ".offsetY", ConfigCodecs.DOUBLE, value.offsetY());
        config.set(path + ".offsetZ", ConfigCodecs.DOUBLE, value.offsetZ());
        config.set(path + ".speed", ConfigCodecs.DOUBLE, value.speed());
    }
}
