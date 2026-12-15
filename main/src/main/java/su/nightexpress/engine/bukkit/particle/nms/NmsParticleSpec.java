package su.nightexpress.engine.bukkit.particle.nms;

import org.bukkit.Particle;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.bukkit.particle.ParticleSpec;

@NullMarked
record NmsParticleSpec(Particle particle,
                       Object nmsOptions,
                       String serialized,
                       String optionsPayload) implements ParticleSpec {
}