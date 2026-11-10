package su.nightexpress.engine0.ui.inventory.action.type;

import org.bukkit.event.inventory.InventoryClickEvent;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.ui.inventory.Named;
import su.nightexpress.engine0.ui.inventory.action.ActionKeys;
import su.nightexpress.engine0.ui.inventory.action.ItemAction;
import su.nightexpress.engine0.ui.inventory.context.MenuContext;
import su.nightexpress.engine0.ui.inventory.viewer.InventoryViewer;
import su.nightexpress.engine0.ui.inventory.viewer.ViewerContext;

@NullMarked
public record NamedAction<T extends MenuContext>(String name,
                                                 ItemAction<T> action) implements KeyedAction<T>, Named {

    @Override
    public String getKey() {
        return ActionKeys.TYPE;
    }

    @Override
    public void execute(InventoryViewer<? extends T> viewer, ViewerContext<? extends T> context,
                        InventoryClickEvent event) {
        this.action.execute(viewer, context, event);
    }
}
