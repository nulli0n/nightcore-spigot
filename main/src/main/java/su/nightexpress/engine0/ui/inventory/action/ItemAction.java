package su.nightexpress.engine0.ui.inventory.action;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine0.ui.inventory.context.MenuContext;
import su.nightexpress.engine0.ui.inventory.viewer.InventoryViewer;

@FunctionalInterface
@NullMarked
public interface ItemAction<T extends MenuContext> {

    /**
     * Executes the action.
     * 
     * @param context The context of the action, containing information about the viewer and any bound object.
     */
    void execute(InventoryViewer<? extends T> viewer, ActionContext<? extends T> context);

    @Nullable
    static <T extends MenuContext> ItemAction<T> combine(@Nullable ItemAction<? super T> first,
                                                         @Nullable ItemAction<? super T> second) {
        if (first == null) return second == null ? null : second::execute;
        if (second == null) return first::execute;
        return (viewer, ctx) -> {
            first.execute(viewer, ctx);
            second.execute(viewer, ctx);
        };
    }
}
