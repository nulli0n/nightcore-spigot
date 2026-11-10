package su.nightexpress.engine0.ui.inventory.engine.controller;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.component.BaseEventController;
import su.nightexpress.engine0.ui.inventory.engine.MenuEngine;
import su.nightexpress.engine0.ui.inventory.engine.MenuSessionManager;
import su.nightexpress.engine0.ui.inventory.viewer.InventoryViewer;
import su.nightexpress.nightcore.NightCorePlugin;

@NullMarked
public class MenuClickController extends BaseEventController {

    private final MenuEngine         engine;
    private final MenuSessionManager sessionManager;

    public MenuClickController(NightCorePlugin plugin,
                               MenuEngine engine,
                               MenuSessionManager sessionManager) {
        super(plugin);
        this.engine = engine;
        this.sessionManager = sessionManager;
    }

    @Override
    protected void onControllerReload() {

    }

    @Override
    protected void onControllerShutdown() {

    }

    @Override
    protected void onControllerStart() {

    }

    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onMenuItemClick(InventoryClickEvent event) {
        if (!(event.getWhoClicked() instanceof Player player)) return;

        InventoryViewer<?> viewer = this.sessionManager.getSession(player);
        if (viewer == null) return;

        this.engine.handleClick(player, event, viewer);
    }

    @EventHandler(priority = EventPriority.NORMAL, ignoreCancelled = true)
    public void onMenuItemDrag(InventoryDragEvent event) {
        Player player = (Player) event.getWhoClicked();

        InventoryViewer<?> viewer = this.sessionManager.getSession(player);
        if (viewer == null) return;

        this.engine.handleDrag(player, event, viewer);
    }

    @EventHandler(priority = EventPriority.NORMAL)
    public void onMenuClose(InventoryCloseEvent event) {
        Player player = (Player) event.getPlayer();

        InventoryViewer<?> viewer = this.sessionManager.getSession(player);
        if (viewer == null) return;

        if (this.sessionManager.isSessionLocked(player)) return;

        this.engine.handleClose(player, event, viewer);
    }
}
