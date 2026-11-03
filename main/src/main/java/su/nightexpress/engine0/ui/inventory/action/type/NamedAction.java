package su.nightexpress.engine0.ui.inventory.action.type;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.ui.inventory.Named;
import su.nightexpress.engine0.ui.inventory.action.ActionContext;
import su.nightexpress.engine0.ui.inventory.action.ActionKeys;
import su.nightexpress.engine0.ui.inventory.action.ItemAction;
import su.nightexpress.engine0.ui.inventory.context.MenuContext;
import su.nightexpress.engine0.ui.inventory.viewer.InventoryViewer;

@NullMarked
public record NamedAction<T extends MenuContext>(String name,
                                                 ItemAction<T> action) implements KeyedAction<T>, Named {

    @Override
    public String getKey() {
        return ActionKeys.TYPE;
    }

    @Override
    public void execute(InventoryViewer<? extends T> viewer, ActionContext<? extends T> context) {
        this.action.execute(viewer, context);
    }
}
