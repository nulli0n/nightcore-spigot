package su.nightexpress.engine.bukkit.particle.nms;

import java.util.Objects;

import org.bukkit.Particle;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;

import su.nightexpress.engine.bukkit.nms.NmsNbtContext;
import su.nightexpress.engine.bukkit.particle.ParticleParseResult;
import su.nightexpress.engine.bukkit.particle.ParticleParser;
import su.nightexpress.engine.bukkit.particle.ParticleSpec;

@NullMarked
public final class NmsParticleParser implements ParticleParser {

    private final NmsNbtContext      nbtContext;
    private final NmsParticleHandles handles;

    public NmsParticleParser(NmsNbtContext nbtContext, NmsParticleHandles handles) {
        this.nbtContext = Objects.requireNonNull(nbtContext);
        this.handles = Objects.requireNonNull(handles);
    }

    @Override
    public ParticleParseResult tryParse(String raw) {
        String trimmed = raw.trim();
        if (trimmed.isEmpty()) {
            return new ParticleParseResult.Failure("Particle definition cannot be empty", 0, null);
        }

        StringReader reader = new StringReader(trimmed);
        try {
            Object nmsOptions = this.handles.readParticle().invokeExact(reader, this.nbtContext.registryAccess());
            reader.skipWhitespace();
            if (reader.canRead()) {
                return new ParticleParseResult.Failure(
                    "Unexpected trailing input",
                    reader.getCursor(),
                    trimmed.substring(reader.getCursor())
                );
            }

            Object nmsType = this.handles.getParticleType().invokeExact(nmsOptions);
            Particle bukkitParticle = (Particle) this.handles.minecraftToBukkit().invokeExact(nmsType);
            return new ParticleParseResult.Success(buildSpec(bukkitParticle, nmsOptions));
        }
        catch (CommandSyntaxException e) {
            return new ParticleParseResult.Failure(
                e.getRawMessage().getString(),
                e.getCursor(),
                e.getContext()
            );
        }
        catch (Error err) {
            throw err;
        }
        catch (Throwable t) {
            throw new IllegalStateException("Unexpected error while parsing particle '" + raw + "'", t);
        }
    }

    @Override
    public ParticleSpec parse(String raw) {
        return switch (this.tryParse(raw)) {
            case ParticleParseResult.Success(ParticleSpec spec) -> spec;
            case ParticleParseResult.Failure failure -> throw new IllegalArgumentException(failure.formattedMessage());
        };
    }

    @Override
    public ParticleSpec fromBukkit(Particle particle) throws IllegalArgumentException {
        return this.fromBukkit(particle, null);
    }

    @Override
    public ParticleSpec fromBukkit(Particle particle, @Nullable Object data) {
        Objects.requireNonNull(particle, "Particle cannot be null");
        Class<?> expected = particle.getDataType();
        if (expected == Void.class && data != null) {
            throw new IllegalArgumentException("Particle " + particle.key() + " does not accept data");
        }
        if (expected != Void.class && (data == null || !expected.isInstance(data))) {
            throw new IllegalArgumentException(
                "Particle " + particle.key() + " requires data of type " + expected.getSimpleName()
            );
        }

        try {
            Object nmsOptions = this.handles.createParticleParam().invokeExact(particle, data);
            return buildSpec(particle, nmsOptions);
        }
        catch (IllegalArgumentException e) {
            throw e;
        }
        catch (Error err) {
            throw err;
        }
        catch (Throwable t) {
            throw new IllegalStateException("Failed to create NMS particle for " + particle.key(), t);
        }
    }

    private NmsParticleSpec buildSpec(Particle particle, Object nmsOptions) throws Throwable {
        String id = particle.key().asString();
        if (particle.getDataType() == Void.class) {
            return new NmsParticleSpec(particle, nmsOptions, id, "");
        }

        Object encoded = this.nbtContext.encode(this.handles.particleCodec(), nmsOptions)
            .getOrThrow(msg -> new IllegalStateException("Failed to encode particle '" + id + "': " + msg));

        if (!this.handles.compoundTagClass().isInstance(encoded)) {
            return new NmsParticleSpec(particle, nmsOptions, id, "");
        }

        Object copy = this.handles.copyCompoundTag().invokeExact(encoded);
        this.handles.removeCompoundKey().invokeExact(copy, "type");

        boolean empty = (boolean) this.handles.isCompoundEmpty().invokeExact(copy);
        String payload = empty ? "" : copy.toString();
        String serialized = empty ? id : id + payload;
        return new NmsParticleSpec(particle, nmsOptions, serialized, payload);
    }
}