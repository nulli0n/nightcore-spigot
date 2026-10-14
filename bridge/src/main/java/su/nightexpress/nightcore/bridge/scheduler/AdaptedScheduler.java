package su.nightexpress.nightcore.bridge.scheduler;

import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

@NullMarked
public interface AdaptedScheduler {

    void cancelTasks();

    AdaptedTask runTask(Runnable runnable);

    @Nullable
    AdaptedTask runTask(Entity entity, Runnable runnable);

    AdaptedTask runTask(Location location, Runnable runnable);

    AdaptedTask runTask(Chunk chunk, Runnable runnable);

    AdaptedTask runTaskAsync(Runnable runnable);

    AdaptedTask runTaskLater(Runnable runnable, long delay);

    AdaptedTask runTaskLaterAsync(Runnable runnable, long delay);

    AdaptedTask runTaskTimer(Runnable runnable, long delay, long period);

    AdaptedTask runTaskTimerAsync(Runnable runnable, long delay, long period);
}
