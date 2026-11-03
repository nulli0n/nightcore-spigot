package su.nightexpress.engine0.ui.inventory.condition;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.ui.inventory.condition.type.NamedCondition;
import su.nightexpress.engine0.ui.inventory.context.MenuContext;

@NullMarked
public final class ItemConditions {

    public static final NamedCondition<MenuContext> NEXT_PAGE = new NamedCondition<>("has_next_page",
        (viewer, context) -> {
            return context.canNavigateForward();
        });

    public static final NamedCondition<MenuContext> PREVIOUS_PAGE = new NamedCondition<>("has_previous_page",
        (viewer, context) -> {
            return context.canNavigateBackward();
        });

    private ItemConditions() {
    }

}
