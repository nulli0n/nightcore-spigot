package su.nightexpress.nightcore.bridge.scheduler;

import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitScheduler;
import org.jspecify.annotations.NullMarked;

@NullMarked
public class DefaultBukkitScheduler implements AdaptedScheduler {

    private final JavaPlugin      plugin;
    private final BukkitScheduler scheduler;

    public DefaultBukkitScheduler(JavaPlugin plugin) {
        this.plugin = plugin;
        this.scheduler = plugin.getServer().getScheduler();
    }

    @Override
    public void cancelTasks() {
        this.scheduler.cancelTasks(this.plugin);
    }

    @Override
    public DefaultBukkitTask runTask(Runnable runnable) {
        return new DefaultBukkitTask(this.scheduler.runTask(this.plugin, runnable));
    }

    @Override
    public DefaultBukkitTask runTask(Entity entity, Runnable runnable) {
        return this.runTask(runnable);
    }

    @Override
    public DefaultBukkitTask runTask(Location location, Runnable runnable) {
        return this.runTask(runnable);
    }

    @Override
    public DefaultBukkitTask runTask(Chunk chunk, Runnable runnable) {
        return this.runTask(runnable);
    }

    @Override
    public DefaultBukkitTask runTaskAsync(Runnable runnable) {
        return new DefaultBukkitTask(this.scheduler.runTaskAsynchronously(this.plugin, runnable));
    }

    @Override
    public DefaultBukkitTask runTaskLater(Runnable runnable, long delay) {
        return new DefaultBukkitTask(this.scheduler.runTaskLater(this.plugin, runnable, delay));
    }

    @Override
    public DefaultBukkitTask runTaskLaterAsync(Runnable runnable, long delay) {
        return new DefaultBukkitTask(this.scheduler.runTaskLaterAsynchronously(this.plugin, runnable, delay));
    }

    @Override
    public DefaultBukkitTask runTaskTimer(Runnable runnable, long delay, long period) {
        return new DefaultBukkitTask(this.scheduler.runTaskTimer(this.plugin, runnable, delay, period));
    }

    @Override
    public DefaultBukkitTask runTaskTimerAsync(Runnable runnable, long delay, long period) {
        return new DefaultBukkitTask(this.scheduler.runTaskTimerAsynchronously(this.plugin, runnable, delay, period));
    }
}
