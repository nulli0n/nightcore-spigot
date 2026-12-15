package su.nightexpress.engine.bukkit.particle;

import java.util.List;
import java.util.Optional;

import org.bukkit.Particle;
import org.jspecify.annotations.NullMarked;

@NullMarked
public interface ParticleSupport {

    boolean isConfigurable(Particle particle);

    List<Particle> configurableParticles();

    /**
     * Creates a default ParticleSpec for the given particle type if supported.
     * Returns an empty Optional for unsupported particle types (e.g., Vibration, Trail) or unknown new types.
     * 
     * @param particle the particle type for which to create the default specification
     * @return an Optional containing the default ParticleSpec if supported, otherwise an empty Optional
     */
    Optional<ParticleSpec> createDefault(Particle particle);
}