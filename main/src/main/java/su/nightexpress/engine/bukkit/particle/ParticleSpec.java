package su.nightexpress.engine.bukkit.particle;

import org.bukkit.Particle;
import org.jspecify.annotations.NullMarked;

/**
 * Represents a particle specification, including its type and optional SNBT parameters.
 */
@NullMarked
public interface ParticleSpec {

    Particle particle();

    /**
     * Canonical string in the /particle syntax.
     * Examples: "minecraft:flame" or "minecraft:dust{color:[1.0f,0.0f,0.0f],scale:1.0f}".
     */
    String serialized();

    /**
     * Only the SNBT part of the parameters ("{...}") or an empty string for simple particles.
     */
    String optionsPayload();

    default boolean hasData() {
        return !this.optionsPayload().isEmpty();
    }
}