package su.nightexpress.engine0.ui.inventory.engine.controller;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.component.BaseTaskController;
import su.nightexpress.engine0.ui.inventory.engine.MenuRenderer;
import su.nightexpress.engine0.ui.inventory.engine.MenuSessionManager;
import su.nightexpress.engine0.ui.inventory.viewer.InventoryViewer;
import su.nightexpress.engine0.ui.inventory.viewer.ViewerContext;
import su.nightexpress.nightcore.NightCorePlugin;

@NullMarked
public class MenuRefreshController extends BaseTaskController {

    private final MenuSessionManager sessionManager;
    private final MenuRenderer       renderer;

    public MenuRefreshController(NightCorePlugin plugin, MenuSessionManager sessionManager, MenuRenderer renderer) {
        super(plugin);
        this.sessionManager = sessionManager;
        this.renderer = renderer;
    }

    @Override
    protected void onControllerReload() {

    }

    @Override
    protected void onControllerShutdown() {

    }

    @Override
    protected void onControllerStart() {
        this.addTask(scheduler -> scheduler.runTaskTimer(this::tick, 0, 20L));
    }

    private void tick() {
        for (InventoryViewer<?> viewer : this.sessionManager.getSessions()) {
            ViewerContext<?> context = viewer.getContext();

            this.tickMenu(viewer, context);
        }
    }

    private void tickMenu(InventoryViewer<?> viewer, ViewerContext<?> context) {
        int refreshInterval = context.getMenu().getSettings().refreshInterval();
        if (refreshInterval <= 0) return;
        if (!context.tickRefresh()) return;

        if (context.isCloseRequested()) {
            viewer.getPlayer().closeInventory();
            return;
        }

        context.setRefreshRequired(true);
        this.renderer.render(viewer);
        context.setRefreshRequired(false);
    }
}
