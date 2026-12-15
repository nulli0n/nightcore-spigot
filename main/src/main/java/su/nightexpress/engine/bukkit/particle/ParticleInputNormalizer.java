package su.nightexpress.engine.bukkit.particle;

import org.bukkit.Particle;
import org.jspecify.annotations.NullMarked;

@NullMarked
public final class ParticleInputNormalizer {

    private ParticleInputNormalizer() {
    }

    /**
     * Normalizes user input for particle commands.
     * This method handles various input formats, including raw SNBT and full particle command strings.
     * 
     * @param expectedParticle The particle type expected by the command.
     * @param userInput        The raw input provided by the user.
     * @return A normalized particle string suitable for command execution.
     */
    public static String normalizeForParticle(Particle expectedParticle, String userInput) {
        String trimmed = userInput.trim();
        if (trimmed.isEmpty()) {
            return expectedParticle.key().asString();
        }
        if (trimmed.startsWith("/")) {
            trimmed = trimmed.substring("/".length()).trim();
        }
        if (trimmed.startsWith("particle ")) {
            trimmed = trimmed.substring("particle ".length()).trim();
        }

        if (trimmed.startsWith("{")) {
            return expectedParticle.key().asString() + trimmed;
        }
        return trimmed;
    }
}