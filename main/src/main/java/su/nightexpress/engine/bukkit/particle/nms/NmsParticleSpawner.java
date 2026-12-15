package su.nightexpress.engine.bukkit.particle.nms;

import java.util.Objects;

import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.bukkit.particle.ParticleSpawnOptions;
import su.nightexpress.engine.bukkit.particle.ParticleSpawner;
import su.nightexpress.engine.bukkit.particle.ParticleSpec;

@NullMarked
public final class NmsParticleSpawner implements ParticleSpawner {

    private final NmsParticleHandles handles;

    public NmsParticleSpawner(NmsParticleHandles handles) {
        this.handles = Objects.requireNonNull(handles);
    }

    @Override
    public void spawn(ParticleSpec spec, Location location, ParticleSpawnOptions options) {
        World world = location.getWorld();
        if (world == null) return;

        Object nmsOptions = unwrap(spec);
        try {
            Object serverLevel = this.handles.worldHandle().invokeExact(world);
            this.handles.sendWorldParticles().invokeExact(
                serverLevel, nmsOptions,
                false, false,
                location.getX(), location.getY(), location.getZ(),
                options.count(),
                options.offsetX(), options.offsetY(), options.offsetZ(),
                options.speed()
            );
        }
        catch (Error err) {
            throw err;
        }
        catch (Throwable t) {
            throw new IllegalStateException("Failed to spawn particle " + spec.serialized(), t);
        }
    }

    @Override
    public void spawn(ParticleSpec spec, Player viewer, Location location, ParticleSpawnOptions options) {
        World world = location.getWorld();
        if (world == null || !world.equals(viewer.getWorld())) return;

        Object nmsOptions = unwrap(spec);
        try {
            Object serverLevel = this.handles.worldHandle().invokeExact(world);
            Object serverPlayer = this.handles.playerHandle().invokeExact(viewer);
            this.handles.sendPlayerParticles().invokeExact(
                serverLevel, serverPlayer, nmsOptions,
                false, false,
                location.getX(), location.getY(), location.getZ(),
                options.count(),
                options.offsetX(), options.offsetY(), options.offsetZ(),
                options.speed()
            );
        }
        catch (Error err) {
            throw err;
        }
        catch (Throwable t) {
            throw new IllegalStateException(
                "Failed to spawn particle " + spec.serialized() + " for " + viewer.getName(), t
            );
        }
    }

    private static Object unwrap(ParticleSpec spec) {
        if (spec instanceof NmsParticleSpec nms) {
            return nms.nmsOptions();
        }
        throw new IllegalArgumentException("Unsupported ParticleSpec implementation: " + spec.getClass().getName());
    }
}