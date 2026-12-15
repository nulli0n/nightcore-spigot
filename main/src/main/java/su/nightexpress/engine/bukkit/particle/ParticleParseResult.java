package su.nightexpress.engine.bukkit.particle;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

@NullMarked
/**
 * Represents the result of parsing a particle input.
 * Can be either a success with a parsed ParticleSpec or a failure with detailed error context.
 */
public sealed interface ParticleParseResult permits ParticleParseResult.Success, ParticleParseResult.Failure {

    record Success(ParticleSpec spec) implements ParticleParseResult {
    }

    record Failure(String message, int cursor, @Nullable String context) implements ParticleParseResult {

        public String formattedMessage() {
            return (this.context == null || this.context.isBlank()) ? this.message : this.message + " at '" +
                this.context + "'";
        }
    }
}