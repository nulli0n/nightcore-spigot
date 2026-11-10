package su.nightexpress.engine0.ui.inventory.action.type;

import java.util.List;

import org.bukkit.event.inventory.InventoryClickEvent;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.ui.inventory.action.ItemAction;
import su.nightexpress.engine0.ui.inventory.context.MenuContext;
import su.nightexpress.engine0.ui.inventory.viewer.InventoryViewer;
import su.nightexpress.engine0.ui.inventory.viewer.ViewerContext;

@NullMarked
public record CompositeAction<T extends MenuContext>(List<ItemAction<? super T>> actions) implements ItemAction<T> {

    @Override
    public void execute(InventoryViewer<? extends T> viewer, ViewerContext<? extends T> context,
                        InventoryClickEvent event) {
        for (ItemAction<? super T> action : actions) {
            action.execute(viewer, context, event);
        }
    }
}
