package su.nightexpress.engine0.ui.inventory.action;

import org.bukkit.event.inventory.InventoryClickEvent;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine0.ui.inventory.context.MenuContext;
import su.nightexpress.engine0.ui.inventory.viewer.InventoryViewer;
import su.nightexpress.engine0.ui.inventory.viewer.ViewerContext;

@FunctionalInterface
@NullMarked
public interface ItemAction<T extends MenuContext> {

    /**
     * Executes the action.
     * 
     * @param context The context of the action, containing information about the viewer and any bound object.
     * @param event   The inventory click event that triggered this action.
     */
    void execute(InventoryViewer<? extends T> viewer, ViewerContext<? extends T> context, InventoryClickEvent event);

    @Nullable
    static <T extends MenuContext> ItemAction<T> combine(@Nullable ItemAction<? super T> first,
                                                         @Nullable ItemAction<? super T> second) {
        if (first == null) return second == null ? null : second::execute;
        if (second == null) return first::execute;
        return (viewer, ctx, event) -> {
            first.execute(viewer, ctx, event);
            second.execute(viewer, ctx, event);
        };
    }
}
