package su.nightexpress.engine.bukkit.particle;

import org.bukkit.Particle;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

@NullMarked
public interface ParticleParser {

    ParticleParseResult tryParse(String raw);

    ParticleSpec parse(String raw) throws IllegalArgumentException;

    ParticleSpec fromBukkit(Particle particle) throws IllegalArgumentException;

    ParticleSpec fromBukkit(Particle particle, @Nullable Object data) throws IllegalArgumentException;
}