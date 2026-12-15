package su.nightexpress.engine.bukkit.particle;

import org.jspecify.annotations.NullMarked;

/**
 * Represents the options for spawning particles, including count, offsets, and speed.
 */
@NullMarked
public record ParticleSpawnOptions(int count,
                                   double offsetX,
                                   double offsetY,
                                   double offsetZ,
                                   double speed) {

    public static final ParticleSpawnOptions SINGLE = new ParticleSpawnOptions(1, 0, 0, 0, 0);

    public ParticleSpawnOptions {
        if (count < 0) {
            throw new IllegalArgumentException("Particle count cannot be negative: " + count);
        }
    }

    public static ParticleSpawnOptions of(int count, double offsetX, double offsetY, double offsetZ, double speed) {
        return new ParticleSpawnOptions(count, offsetX, offsetY, offsetZ, speed);
    }
}