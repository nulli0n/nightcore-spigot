package su.nightexpress.engine0;

import org.bukkit.Color;
import org.bukkit.Particle;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.bukkit.codec.BukkitColorCodec;
import su.nightexpress.engine0.bukkit.codec.BukkitTitleCodec;
import su.nightexpress.engine0.bukkit.particle.ParticleDataConverter;
import su.nightexpress.engine0.bukkit.particle.ParticleEffect;
import su.nightexpress.engine0.bukkit.particle.codec.DustOptionsCodec;
import su.nightexpress.engine0.bukkit.particle.codec.DustTransitionCodec;
import su.nightexpress.engine0.bukkit.particle.codec.ParticleEffectCodec;
import su.nightexpress.engine0.bukkit.particle.codec.SpellCodec;
import su.nightexpress.engine0.bukkit.particle.data.BlockDataParticleDataAdapter;
import su.nightexpress.engine0.bukkit.particle.data.FloatParticleDataAdapter;
import su.nightexpress.engine0.bukkit.particle.data.ItemStackParticleDataAdapter;
import su.nightexpress.engine0.bukkit.title.BukkitTitle;
import su.nightexpress.engine0.id.Identifier;
import su.nightexpress.engine0.id.codec.IdentifierCodec;
import su.nightexpress.engine0.text.layout.LayoutComponent;
import su.nightexpress.engine0.text.layout.LayoutComponentGroup;
import su.nightexpress.engine0.text.layout.TextLayout;
import su.nightexpress.engine0.text.layout.codec.LayoutComponentCodec;
import su.nightexpress.engine0.text.layout.codec.LayoutComponentGroupCodec;
import su.nightexpress.engine0.text.layout.codec.TextLayoutCodec;
import su.nightexpress.nightcore.bridge.reflect.TypeReference;
import su.nightexpress.nightcore.configuration.codec.ConfigCodecs;
import su.nightexpress.nightcore.util.Version;

@NullMarked
public final class EngineCodecRegistrar {

    private EngineCodecRegistrar() {
    }

    public static void register() {
        ConfigCodecs.register(Identifier.class, IdentifierCodec.INSTANCE);

        ConfigCodecs.register(TextLayout.class, TextLayoutCodec.INSTANCE);
        ConfigCodecs.register(LayoutComponent.class, LayoutComponentCodec.INSTANCE);
        ConfigCodecs.register(LayoutComponentGroup.class, LayoutComponentGroupCodec.INSTANCE);

        ConfigCodecs.register(Color.class, BukkitColorCodec.INSTANCE);
        ConfigCodecs.register(BukkitTitle.class, BukkitTitleCodec.INSTANCE);

        ConfigCodecs.register(Particle.DustOptions.class, DustOptionsCodec.INSTANCE);
        if (Version.isAtLeast(Version.MC_1_21_10)) {
            ConfigCodecs.register(Particle.Spell.class, SpellCodec.INSTANCE);
        }
        ConfigCodecs.register(Particle.DustTransition.class, DustTransitionCodec.INSTANCE);
        ConfigCodecs.register(new TypeReference<ParticleEffect<?>>() {

        }, ParticleEffectCodec.INSTANCE);

        ParticleDataConverter.registerAdapter(new BlockDataParticleDataAdapter());
        ParticleDataConverter.registerAdapter(new FloatParticleDataAdapter());
        ParticleDataConverter.registerAdapter(new ItemStackParticleDataAdapter());
    }
}
