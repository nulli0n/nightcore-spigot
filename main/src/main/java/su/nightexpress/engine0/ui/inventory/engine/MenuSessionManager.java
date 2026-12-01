package su.nightexpress.engine0.ui.inventory.engine;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

import org.bukkit.entity.Player;
import org.bukkit.inventory.InventoryView;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine0.ui.inventory.Menu;
import su.nightexpress.engine0.ui.inventory.context.MenuContext;
import su.nightexpress.engine0.ui.inventory.viewer.InventoryViewer;
import su.nightexpress.engine0.ui.inventory.viewer.ViewerContext;
import su.nightexpress.nightcore.util.bridge.Software;

@NullMarked
public class MenuSessionManager {

    private final Map<UUID, InventoryViewer<?>> viewers;
    private final Set<UUID>                     lockedSessions;

    public MenuSessionManager() {
        this.viewers = new HashMap<>();
        this.lockedSessions = new HashSet<>();
    }

    public void removeSession(Player player) {
        this.viewers.remove(player.getUniqueId());
        this.unlockSession(player);
    }

    public void addSession(Player player, InventoryViewer<?> viewer) {
        this.viewers.put(player.getUniqueId(), viewer);
        this.unlockSession(player);
    }

    public boolean isSessionLocked(Player player) {
        return this.lockedSessions.contains(player.getUniqueId());
    }

    public void lockSession(Player player) {
        this.lockedSessions.add(player.getUniqueId());
    }

    public void unlockSession(Player player) {
        this.lockedSessions.remove(player.getUniqueId());
    }

    public Collection<InventoryViewer<?>> getSessions() {
        return Set.copyOf(this.viewers.values());
    }

    public @Nullable InventoryViewer<?> getSession(Player player) {
        InventoryViewer<?> viewer = this.viewers.get(player.getUniqueId());
        if (viewer == null) return null;

        return viewer;
    }

    @SuppressWarnings("unchecked")
    public <T extends MenuContext> @Nullable InventoryViewer<T> getSession(Player player, Menu<T> menu) {
        InventoryViewer<?> viewer = this.viewers.get(player.getUniqueId());
        if (viewer == null) return null;
        if (viewer.getContext().getMenu() != menu) return null;

        return (InventoryViewer<T>) viewer;
    }

    /**
     * Creates a new inventory session for the specified player and menu context.
     * If a session already exists for the player and menu, it will reuse the existing viewer and update its context.
     * Otherwise, a new InventoryViewer and InventoryView will be created.
     * 
     * @param player  the player for whom the session is being created
     * @param menu    the menu associated with the session
     * @param context the menu context to be used for the session
     * @return the created or reused InventoryViewer for the player and menu
     */
    public <T extends MenuContext> InventoryViewer<T> getOrCreateSession(Player player, Menu<T> menu, T context) {
        ViewerContext<T> viewContext;

        InventoryViewer<T> currentViewer = this.getSession(player, menu);
        InventoryView currentView = null;

        if (currentViewer != null) {
            viewContext = currentViewer.getContext();
            currentView = currentViewer.getView();
            viewContext.setMenuContext(context);
        }
        else {
            viewContext = new ViewerContext<>(player, menu, context);
        }

        if (currentView == null || viewContext.isRefreshRequired()) {
            currentView = this.createView(player, menu, viewContext);
            viewContext.setRefreshRequired(false);
        }

        if (currentViewer == null) {
            currentViewer = new InventoryViewer<>(viewContext, currentView);
        }
        else {
            // Update viewer's inventory with the newly created or refreshed InventoryView
            currentViewer.setView(currentView);
        }

        return currentViewer;
    }

    public <T extends MenuContext> InventoryView createView(Player player, Menu<T> menu, ViewerContext<T> context) {
        return Software.get().createView(menu.getSettings().type(), menu.getTitle(context), player);
    }
}
