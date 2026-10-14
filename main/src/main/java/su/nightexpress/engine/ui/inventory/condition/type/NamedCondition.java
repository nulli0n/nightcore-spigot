package su.nightexpress.engine.ui.inventory.condition.type;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.ui.inventory.Named;
import su.nightexpress.engine.ui.inventory.condition.ItemCondition;
import su.nightexpress.engine.ui.inventory.context.MenuContext;
import su.nightexpress.engine.ui.inventory.viewer.InventoryViewer;
import su.nightexpress.engine.ui.inventory.viewer.ViewerContext;

@NullMarked
public record NamedCondition<T extends MenuContext>(String name,
                                                    ItemCondition<T> condition) implements ItemCondition<T>, Named {

    @Override
    public boolean canSeenBy(InventoryViewer<? extends T> viewer, ViewerContext<? extends T> context) {
        return this.condition.canSeenBy(viewer, context);
    }
}
