package su.nightexpress.nightcore.util.bukkit;

import java.util.function.Supplier;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.nightcore.NightCorePlugin;
import su.nightexpress.nightcore.bridge.scheduler.AdaptedTask;
import su.nightexpress.nightcore.util.TimeUtil;

@NullMarked
public class NightTask {

    private final @Nullable AdaptedTask scheduledTask;

    public NightTask(NightCorePlugin plugin, @Nullable AdaptedTask scheduledTask) {
        this.scheduledTask = scheduledTask;
    }

    public static NightTask create(NightCorePlugin plugin, Runnable runnable, int interval) {
        return create(plugin, runnable, TimeUtil.secondsToTicks(interval));
    }

    public static NightTask create(NightCorePlugin plugin, Runnable runnable, long interval) {
        return createTask(plugin, () -> interval <= 0 ? null : plugin.scheduler().runTaskTimer(runnable, 0L, interval));
    }

    public static NightTask createAsync(NightCorePlugin plugin, Runnable runnable, int interval) {
        return createAsync(plugin, runnable, TimeUtil.secondsToTicks(interval));
    }

    public static NightTask createAsync(NightCorePlugin plugin, Runnable runnable, long interval) {
        return createTask(plugin, () -> {
            if (interval <= 0) return null;

            return plugin.scheduler().runTaskTimerAsync(runnable, 0L, interval);
        });
    }

    private static NightTask createTask(NightCorePlugin plugin, Supplier<AdaptedTask> supplier) {
        AdaptedTask scheduledTask = supplier.get();
        return new NightTask(plugin, scheduledTask);
    }

    @Nullable
    public AdaptedTask getScheduledTask() {
        return this.scheduledTask;
    }

    public boolean isValid() {
        return this.scheduledTask != null;
    }

    @Deprecated
    public boolean isRunning() {
        return this.isValid();
    }

    public boolean stop() {
        if (this.scheduledTask == null) return false;

        this.scheduledTask.cancel();
        return true;
    }
}
