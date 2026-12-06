package su.nightexpress.engine.ui.inventory.condition.type;

import java.util.List;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.ui.inventory.condition.ItemCondition;
import su.nightexpress.engine.ui.inventory.context.MenuContext;
import su.nightexpress.engine.ui.inventory.viewer.InventoryViewer;
import su.nightexpress.engine.ui.inventory.viewer.ViewerContext;

@NullMarked
public record CompositeCondition<T extends MenuContext>(List<ItemCondition<T>> conditions) implements ItemCondition<T> {

    @Override
    public boolean canSeenBy(InventoryViewer<? extends T> viewer, ViewerContext<? extends T> context) {
        return this.conditions.isEmpty() || this.conditions.stream().allMatch(c -> c.canSeenBy(viewer, context));
    }

}
