package su.nightexpress.engine0.ui.inventory.action;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.ui.inventory.action.type.NamedAction;
import su.nightexpress.engine0.ui.inventory.context.MenuContext;

@NullMarked
public final class ItemActions {

    public static final NamedAction<MenuContext> NEXT_PAGE = new NamedAction<>("next_page",
        (viewer, context, event) -> {
            if (!context.canNavigateForward()) return;

            context.setCurrentPage(context.getCurrentPage() + 1);
            context.setRefreshRequired(true);
        });

    public static final NamedAction<MenuContext> PREVIOUS_PAGE = new NamedAction<>("previous_page",
        (viewer, context, event) -> {
            if (!context.canNavigateBackward()) return;

            context.setCurrentPage(context.getCurrentPage() - 1);
            context.setRefreshRequired(true);
        });

    public static final NamedAction<MenuContext> CLOSE = new NamedAction<>("close_menu",
        (viewer, context, event) -> {
            context.getPlayer().closeInventory();
        });

    private ItemActions() {
    }
}
