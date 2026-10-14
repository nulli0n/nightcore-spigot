package su.nightexpress.nightcore.bridge.spigot.scheduler;

import org.bukkit.plugin.java.JavaPlugin;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.nightcore.bridge.scheduler.DefaultBukkitScheduler;

@NullMarked
public class SpigotScheduler extends DefaultBukkitScheduler {

    public SpigotScheduler(JavaPlugin plugin) {
        super(plugin);
    }
}
