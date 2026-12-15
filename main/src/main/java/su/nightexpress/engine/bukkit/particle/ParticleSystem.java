package su.nightexpress.engine.bukkit.particle;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.bukkit.nms.NmsNbtContext;
import su.nightexpress.engine.bukkit.particle.codec.ParticleSpecCodec;
import su.nightexpress.engine.bukkit.particle.nms.NmsParticleHandles;
import su.nightexpress.engine.bukkit.particle.nms.NmsParticleParser;
import su.nightexpress.engine.bukkit.particle.nms.NmsParticleSpawner;
import su.nightexpress.engine.service.PluginAPI;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;

@NullMarked
public final class ParticleSystem implements PluginAPI {

    private final ParticleParser            parser;
    private final ParticleSpawner           spawner;
    private final ParticleSupport           support;
    private final ConfigCodec<ParticleSpec> codec;

    private ParticleSystem(ParticleParser parser,
                           ParticleSpawner spawner,
                           ParticleSupport support,
                           ConfigCodec<ParticleSpec> codec) {
        this.parser = parser;
        this.spawner = spawner;
        this.support = support;
        this.codec = codec;
    }

    public static ParticleSystem create(NmsNbtContext nbtContext) {
        NmsParticleHandles handles = NmsParticleHandles.resolve();
        ParticleParser parser = new NmsParticleParser(nbtContext, handles);
        ParticleSpawner spawner = new NmsParticleSpawner(handles);
        ParticleSupport support = DefaultParticleSupport.createStandard(parser);
        ConfigCodec<ParticleSpec> codec = new ParticleSpecCodec(parser, support);

        return new ParticleSystem(parser, spawner, support, codec);
    }

    public ParticleParser parser() {
        return this.parser;
    }

    public ParticleSpawner spawner() {
        return this.spawner;
    }

    public ParticleSupport support() {
        return this.support;
    }

    public ConfigCodec<ParticleSpec> codec() {
        return this.codec;
    }
}