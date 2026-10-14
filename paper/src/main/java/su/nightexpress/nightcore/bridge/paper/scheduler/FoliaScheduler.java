package su.nightexpress.nightcore.bridge.paper.scheduler;

import java.util.concurrent.TimeUnit;

import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.plugin.java.JavaPlugin;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import io.papermc.paper.threadedregions.scheduler.AsyncScheduler;
import io.papermc.paper.threadedregions.scheduler.GlobalRegionScheduler;
import io.papermc.paper.threadedregions.scheduler.RegionScheduler;
import io.papermc.paper.threadedregions.scheduler.ScheduledTask;
import su.nightexpress.nightcore.bridge.scheduler.AdaptedScheduler;

@NullMarked
public class FoliaScheduler implements AdaptedScheduler {

    private static final long ZERO_DELAY = 0L;

    private final JavaPlugin            plugin;
    private final RegionScheduler       regionScheduler;
    private final GlobalRegionScheduler globalRegionScheduler;
    private final AsyncScheduler        asyncScheduler;

    public FoliaScheduler(JavaPlugin plugin) {
        this.plugin = plugin;
        this.regionScheduler = plugin.getServer().getRegionScheduler();
        this.globalRegionScheduler = plugin.getServer().getGlobalRegionScheduler();
        this.asyncScheduler = plugin.getServer().getAsyncScheduler();
    }

    @Override
    public void cancelTasks() {
        this.globalRegionScheduler.cancelTasks(this.plugin);
        this.asyncScheduler.cancelTasks(this.plugin);
    }

    @Override
    public FoliaScheduledTask runTask(Runnable runnable) {
        return new FoliaScheduledTask(this.globalRegionScheduler.run(this.plugin, task -> runnable.run()));
    }

    @Override
    @Nullable
    public FoliaScheduledTask runTask(Entity entity, Runnable runnable) {
        ScheduledTask scheduledTask = entity.getScheduler().run(this.plugin, task -> runnable.run(), null);
        return scheduledTask == null ? null : new FoliaScheduledTask(scheduledTask);
    }

    @Override
    public FoliaScheduledTask runTask(Location location, Runnable runnable) {
        return new FoliaScheduledTask(this.regionScheduler.run(this.plugin, location, task -> runnable.run()));
    }

    @Override
    public FoliaScheduledTask runTask(Chunk chunk, Runnable runnable) {
        return new FoliaScheduledTask(this.regionScheduler.run(this.plugin, chunk.getWorld(), chunk.getX(), chunk
            .getZ(), task -> runnable.run()));
    }

    @Override
    public FoliaScheduledTask runTaskAsync(Runnable runnable) {
        return new FoliaScheduledTask(this.asyncScheduler.runNow(this.plugin, task -> runnable.run()));
    }

    @Override
    public FoliaScheduledTask runTaskLater(Runnable runnable, long delay) {
        if (delay <= ZERO_DELAY) {
            return this.runTask(runnable);
        }
        return new FoliaScheduledTask(this.globalRegionScheduler.runDelayed(this.plugin, task -> runnable.run(),
            delay));
    }

    @Override
    public FoliaScheduledTask runTaskLaterAsync(Runnable runnable, long delay) {
        if (delay <= ZERO_DELAY) {
            return this.runTaskAsync(runnable);
        }
        long delayMs = ticksToMillis(delay);

        return new FoliaScheduledTask(this.asyncScheduler.runDelayed(this.plugin, task -> runnable.run(), delayMs,
            TimeUnit.MILLISECONDS));
    }

    @Override

    public FoliaScheduledTask runTaskTimer(Runnable runnable, long delay, long period) {
        return new FoliaScheduledTask(this.globalRegionScheduler.runAtFixedRate(this.plugin, task -> runnable.run(),
            fixDelay(delay), period));
    }

    @Override
    public FoliaScheduledTask runTaskTimerAsync(Runnable runnable, long delay, long period) {
        long delayMs = fixDelay(ticksToMillis(delay));
        long periodMs = ticksToMillis(period);

        return new FoliaScheduledTask(this.asyncScheduler.runAtFixedRate(this.plugin, task -> runnable.run(), delayMs,
            periodMs, TimeUnit.MILLISECONDS));
    }

    private static long fixDelay(long delay) {
        return delay <= 0 ? 1L : delay;
    }

    private static long ticksToMillis(long ticks) {
        return ticks * 50L;
    }
}
