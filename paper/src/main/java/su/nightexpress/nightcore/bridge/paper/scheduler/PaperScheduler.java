package su.nightexpress.nightcore.bridge.paper.scheduler;

import org.bukkit.plugin.java.JavaPlugin;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.nightcore.bridge.scheduler.DefaultBukkitScheduler;

@NullMarked
public class PaperScheduler extends DefaultBukkitScheduler {

    public PaperScheduler(JavaPlugin plugin) {
        super(plugin);
    }
}
