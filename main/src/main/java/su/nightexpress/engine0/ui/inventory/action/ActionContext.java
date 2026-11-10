package su.nightexpress.engine0.ui.inventory.action;

import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.ui.inventory.Menu;
import su.nightexpress.engine0.ui.inventory.context.MenuContext;
import su.nightexpress.engine0.ui.inventory.viewer.ViewerContext;

@NullMarked
@Deprecated
public class ActionContext<T extends MenuContext> extends ViewerContext<T> {

    private final InventoryClickEvent event;

    public ActionContext(Player player, Menu<T> menu, T menuContext, InventoryClickEvent event) {
        super(player, menu, menuContext);
        this.event = event;
    }

    public InventoryClickEvent getEvent() {
        return this.event;
    }
}
