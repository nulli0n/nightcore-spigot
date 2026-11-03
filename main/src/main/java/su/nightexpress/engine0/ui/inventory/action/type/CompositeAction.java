package su.nightexpress.engine0.ui.inventory.action.type;

import java.util.List;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.ui.inventory.action.ActionContext;
import su.nightexpress.engine0.ui.inventory.action.ItemAction;
import su.nightexpress.engine0.ui.inventory.context.MenuContext;
import su.nightexpress.engine0.ui.inventory.viewer.InventoryViewer;

@NullMarked
public record CompositeAction<T extends MenuContext>(List<ItemAction<? super T>> actions) implements ItemAction<T> {

    @Override
    public void execute(InventoryViewer<? extends T> viewer, ActionContext<? extends T> context) {
        for (ItemAction<? super T> action : actions) {
            action.execute(viewer, context);
        }
    }
}
