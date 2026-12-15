package su.nightexpress.engine.bukkit.particle.codec;

import java.util.Objects;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.bukkit.particle.ParticleParseResult;
import su.nightexpress.engine.bukkit.particle.ParticleParser;
import su.nightexpress.engine.bukkit.particle.ParticleSpec;
import su.nightexpress.engine.bukkit.particle.ParticleSupport;
import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;
import su.nightexpress.nightcore.configuration.exception.CodecReadException;

@NullMarked
public final class ParticleSpecCodec implements ConfigCodec<ParticleSpec> {

    private final ParticleParser  parser;
    private final ParticleSupport support;

    public ParticleSpecCodec(ParticleParser parser, ParticleSupport support) {
        this.parser = Objects.requireNonNull(parser);
        this.support = Objects.requireNonNull(support);
    }

    @Override
    public ParticleSpec read(FileConfig config, String path) throws CodecReadException {
        String raw = config.getString(path);
        if (raw == null || raw.isBlank()) {
            throw new CodecReadException("Missing particle definition at '" + path + "'");
        }

        return switch (this.parser.tryParse(raw)) {
            case ParticleParseResult.Failure failure -> throw new CodecReadException(
                "Invalid particle '" + raw + "' at '" + path + "': " + failure.formattedMessage()
            );
            case ParticleParseResult.Success(ParticleSpec spec) -> {
                if (!this.support.isConfigurable(spec.particle())) {
                    throw new CodecReadException(
                        "Particle '" + spec.particle().key() + "' at '" + path + "' is not supported in configs"
                    );
                }
                yield spec;
            }
        };
    }

    @Override
    public void write(FileConfig config, String path, ParticleSpec value) {
        config.set(path, value.serialized());
    }
}