package su.nightexpress.engine0.ui.inventory.condition;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine0.ui.inventory.context.MenuContext;
import su.nightexpress.engine0.ui.inventory.viewer.InventoryViewer;
import su.nightexpress.engine0.ui.inventory.viewer.ViewerContext;

@FunctionalInterface
@NullMarked
public interface ItemCondition<T extends MenuContext> {

    boolean canSeenBy(InventoryViewer<? extends T> viewer, ViewerContext<? extends T> context);

    @Nullable
    static <T extends MenuContext> ItemCondition<T> combine(@Nullable ItemCondition<? super T> first,
                                                            @Nullable ItemCondition<? super T> second) {
        if (first == null) return second == null ? null : second::canSeenBy;
        if (second == null) return first::canSeenBy;
        return (viewer, ctx) -> first.canSeenBy(viewer, ctx) && second.canSeenBy(viewer, ctx);
    }
}
