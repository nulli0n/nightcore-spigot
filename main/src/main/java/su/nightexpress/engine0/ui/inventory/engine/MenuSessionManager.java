package su.nightexpress.engine0.ui.inventory.engine;

import java.util.Collection;
import java.util.HashMap;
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

    public MenuSessionManager() {
        this.viewers = new HashMap<>();
    }

    public void removeSession(Player player) {
        this.viewers.remove(player.getUniqueId());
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

    public <T extends MenuContext> InventoryViewer<T> createSession(Player player, Menu<T> menu, T context) {
        ViewerContext<T> viewContext;

        InventoryViewer<T> currentViewer = this.getSession(player, menu);
        InventoryView currentView = null;

        if (currentViewer != null) {
            viewContext = currentViewer.getContext();
            currentView = currentViewer.getView();
        }
        else {
            viewContext = new ViewerContext<>(player, menu, context);
        }

        if (currentView == null || viewContext.isRefreshRequired()) {
            currentView = this.createView(player, menu, viewContext);
        }

        if (currentViewer == null) {
            currentViewer = new InventoryViewer<>(viewContext, currentView);
        }

        this.viewers.put(player.getUniqueId(), currentViewer);

        return currentViewer;
    }

    public <T extends MenuContext> InventoryView createView(Player player, Menu<T> menu, ViewerContext<T> context) {
        return Software.get().createView(menu.getSettings().type(), menu.getTitle(context), player);
    }
}
