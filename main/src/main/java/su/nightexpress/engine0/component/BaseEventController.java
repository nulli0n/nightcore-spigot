package su.nightexpress.engine0.component;

import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.nightcore.NightCorePlugin;

@NullMarked
public abstract class BaseEventController extends BasePluginComponent implements Listener {

    protected final NightCorePlugin plugin;

    public BaseEventController(NightCorePlugin plugin) {
        super();
        this.plugin = plugin;
    }

    protected abstract void onControllerStart();

    protected abstract void onControllerShutdown();

    protected abstract void onControllerReload();

    @Override
    protected final void onStart() {
        this.plugin.getPluginManager().registerEvents(this, this.plugin);

        this.onControllerStart();
    }

    @Override
    protected final void onShutdown() {
        // Automatically unregister all Bukkit events inside this class
        HandlerList.unregisterAll(this);

        // Fire an optional cleanup method for subclasses
        this.onControllerShutdown();
    }

    @Override
    protected final void onReload() {
        this.onControllerReload();
    }
}