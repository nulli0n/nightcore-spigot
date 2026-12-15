package su.nightexpress.engine.bukkit.particle;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.jspecify.annotations.NullMarked;

@NullMarked
public interface ParticleSpawner {

    void spawn(ParticleSpec spec, Location location, ParticleSpawnOptions options);

    void spawn(ParticleSpec spec, Player viewer, Location location, ParticleSpawnOptions options);
}