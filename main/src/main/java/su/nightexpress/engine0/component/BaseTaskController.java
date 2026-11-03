package su.nightexpress.engine0.component;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.nightcore.NightCorePlugin;
import su.nightexpress.nightcore.bridge.scheduler.AdaptedScheduler;
import su.nightexpress.nightcore.bridge.scheduler.AdaptedTask;

@NullMarked
public abstract class BaseTaskController extends BasePluginComponent {

    protected final NightCorePlugin   plugin;
    protected final AdaptedScheduler  scheduler;
    protected final List<AdaptedTask> tasks;

    public BaseTaskController(NightCorePlugin plugin) {
        super();
        this.plugin = plugin;
        this.scheduler = plugin.scheduler();
        this.tasks = new ArrayList<>();
    }

    protected abstract void onControllerStart();

    protected abstract void onControllerShutdown();

    protected abstract void onControllerReload();

    @Override
    protected final void onStart() {
        this.onControllerStart();
    }

    @Override
    protected final void onShutdown() {
        // Automatically kill all tasks started by this controller
        this.stopTasks();

        // Fire an optional cleanup method for subclasses
        this.onControllerShutdown();
    }

    @Override
    protected final void onReload() {
        this.onControllerReload();
    }

    public void stopTasks() {
        this.tasks.forEach(AdaptedTask::cancel);
        this.tasks.clear();
    }

    protected void addTask(Function<AdaptedScheduler, AdaptedTask> taskSupplier) {
        AdaptedTask task = taskSupplier.apply(this.scheduler);
        this.tasks.add(task);
    }
}
