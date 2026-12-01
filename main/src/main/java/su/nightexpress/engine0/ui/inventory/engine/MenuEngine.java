package su.nightexpress.engine0.ui.inventory.engine;

import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.jspecify.annotations.NullMarked;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import su.nightexpress.engine0.action.ActionResult;
import su.nightexpress.engine0.ui.inventory.Menu;
import su.nightexpress.engine0.ui.inventory.context.MenuContext;
import su.nightexpress.engine0.ui.inventory.item.MenuItem;
import su.nightexpress.engine0.ui.inventory.registry.MenuKey;
import su.nightexpress.engine0.ui.inventory.registry.MenuRegistry;
import su.nightexpress.engine0.ui.inventory.viewer.InventoryViewer;
import su.nightexpress.engine0.ui.inventory.viewer.ViewerContext;
import su.nightexpress.nightcore.NightCorePlugin;
import su.nightexpress.nightcore.core.CoreConfig;
import su.nightexpress.nightcore.core.config.EngineLang;
import su.nightexpress.nightcore.util.placeholder.CommonPlaceholders;

@NullMarked
public class MenuEngine {

    private static final Logger LOGGER = LoggerFactory.getLogger(MenuEngine.class);

    private final NightCorePlugin    plugin;
    private final MenuRegistry       registry;
    private final MenuSessionManager sessionManager;
    private final MenuRenderer       renderer;

    public MenuEngine(NightCorePlugin plugin,
                      MenuRegistry registry,
                      MenuSessionManager sessionManager,
                      MenuRenderer renderer) {
        this.plugin = plugin;
        this.registry = registry;
        this.sessionManager = sessionManager;
        this.renderer = renderer;
    }

    public <T extends MenuContext> void closeForAll(MenuKey<T> key) {
        Menu<T> menu = this.registry.get(key);
        if (menu != null) {
            this.closeForAll(menu);
        }
    }

    public <T extends MenuContext> void closeForAll(Menu<T> menu) {
        this.sessionManager.getSessions().stream()
            .filter(viewer -> viewer.getContext().getMenu() == menu)
            .forEach(viewer -> {
                Player player = viewer.getPlayer();
                if (player.isOnline()) {
                    player.closeInventory();
                }
                this.sessionManager.removeSession(player);
            });
    }

    public ActionResult refreshMenu(Player player) {
        InventoryViewer<?> viewer = this.sessionManager.getSession(player);
        if (viewer == null) return ActionResult.fail(EngineLang.MESSAGE_UI_NO_CURRENT_MENU);

        return this.refreshMenu(viewer);
    }

    public <T extends MenuContext> ActionResult refreshMenu(InventoryViewer<T> viewer) {
        Menu<T> menu = viewer.getContext().getMenu();
        T context = viewer.getContext().getMenuContext();

        viewer.getContext().setRefreshRequired(true);

        return this.openMenu(viewer.getPlayer(), menu, context);
    }

    public <T extends MenuContext> ActionResult openMenu(Player player, MenuKey<T> key, T context) {
        Menu<T> menu = this.registry.get(key);
        if (menu == null) {
            LOGGER.warn("Menu not found for key: {}", key);
            return ActionResult.fail(EngineLang.MESSAGE_UI_MENU_NOT_FOUND, ctx -> ctx
                .with(CommonPlaceholders.GENERIC_VALUE, () -> key.id().value())
            );
        }

        return this.openMenu(player, menu, context);
    }

    public <T extends MenuContext> ActionResult openMenu(Player player, Menu<T> menu, T context) {
        if (!player.isOnline()) {
            return ActionResult.fail(); // Player is not online, cannot open menu.
        }

        InventoryViewer<?> currentSession = this.sessionManager.getSession(player);
        InventoryViewer<T> viewer = this.sessionManager.getOrCreateSession(player, menu, context);

        // Render the menu for the viewer.
        this.renderer.render(viewer);

        if (viewer.getContext().isCloseRequested()) {
            player.closeInventory();
            return ActionResult.fail();
        }

        // Lock current session if it is the same to prevent it from being purged
        // by InventoryCloseEvent fired by Player#openInventory() call.
        if (currentSession == viewer) {
            this.sessionManager.lockSession(player);
        }

        player.openInventory(viewer.getView());

        // Unlock the session after opening the inventory to allow it to be properly managed by InventoryCloseEvent.
        this.sessionManager.unlockSession(player);
        this.sessionManager.addSession(player, viewer);

        return ActionResult.ok();
    }

    public void handleClick(Player player, InventoryClickEvent event) {
        InventoryViewer<?> viewer = this.sessionManager.getSession(player);
        if (viewer == null) return;

        this.handleClick(player, event, viewer);
    }

    public void handleDrag(Player player, InventoryDragEvent event) {
        InventoryViewer<?> viewer = this.sessionManager.getSession(player);
        if (viewer == null) return;

        this.handleDrag(player, event, viewer);
    }

    public void handleClose(Player player, InventoryCloseEvent event) {
        InventoryViewer<?> viewer = this.sessionManager.getSession(player);
        if (viewer == null) return;

        this.handleClose(player, event, viewer);
    }

    public <T extends MenuContext> void handleClick(Player player, InventoryClickEvent event,
                                                    InventoryViewer<T> viewer) {
        ViewerContext<T> viewContext = viewer.getContext();
        Menu<T> menu = viewContext.getMenu();
        T menuContext = viewContext.getMenuContext();

        event.setCancelled(menu.shouldCancelClick(viewer, event));

        if (!viewContext.canClickAgain()) return;
        viewContext.setNextClickIn(System.currentTimeMillis() + CoreConfig.MENU_CLICK_COOLDOWN.get());

        // Handle menu clicks next server tick to handle them out of the InventoryClickEvent.
        this.plugin.runTask(player, () -> {
            menu.onClick(viewContext, event);

            if (viewContext.isCloseRequested()) {
                player.closeInventory();
                return;
            }

            int slot = event.getRawSlot();

            MenuItem<T> clickedItem = viewContext.getResolvedItem(slot);
            if (clickedItem != null && clickedItem.hasAction()) {
                // Ensure that player still has access to the button.
                if (!clickedItem.isVisibleFor(viewer, viewContext)) {
                    this.renderer.render(viewer);
                    return;
                }

                clickedItem.performAction(viewer, viewContext, event);

                if (viewContext.isCloseRequested()) {
                    player.closeInventory();
                    return;
                }

                if (viewContext.isRefreshRequired()) {
                    // Reopen the menu if a refresh is required.
                    // This will create new InventoryView with new title.
                    this.openMenu(player, menu, menuContext);
                    viewContext.setRefreshRequired(false);
                }
            }
        });
    }

    public <T extends MenuContext> void handleDrag(Player player, InventoryDragEvent event, InventoryViewer<T> viewer) {
        event.setCancelled(true);

        ViewerContext<T> viewContext = viewer.getContext();
        Menu<T> menu = viewContext.getMenu();

        menu.onDrag(viewContext, event);
    }

    public <T extends MenuContext> void handleClose(Player player, InventoryCloseEvent event,
                                                    InventoryViewer<T> viewer) {
        ViewerContext<T> viewContext = viewer.getContext();
        Menu<T> menu = viewContext.getMenu();

        viewContext.clearDisplay();
        viewContext.clearClickCooldown();
        menu.onClose(viewContext, event);

        this.sessionManager.removeSession(player);
    }
}
