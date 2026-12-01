package su.nightexpress.engine0.ui.inventory.viewer;

import org.bukkit.entity.Player;
import org.bukkit.inventory.InventoryView;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.ui.inventory.Menu;
import su.nightexpress.engine0.ui.inventory.context.MenuContext;

@NullMarked
public class InventoryViewer<T extends MenuContext> {

    private final ViewerContext<T> context;

    private InventoryView view;

    public InventoryViewer(ViewerContext<T> context, InventoryView view) {
        this.context = context;
        this.view = view;
    }

    public Player getPlayer() {
        return this.context.getPlayer();
    }

    public ViewerContext<T> getContext() {
        return this.context;
    }

    public Menu<T> getMenu() {
        return this.context.getMenu();
    }

    public T getMenuContext() {
        return this.context.getMenuContext();
    }

    public InventoryView getView() {
        return this.view;
    }

    public void setView(InventoryView view) {
        this.view = view;
    }
}
