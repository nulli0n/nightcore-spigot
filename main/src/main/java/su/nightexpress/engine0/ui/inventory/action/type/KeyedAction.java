package su.nightexpress.engine0.ui.inventory.action.type;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.ui.inventory.action.ItemAction;
import su.nightexpress.engine0.ui.inventory.context.MenuContext;

@NullMarked
public interface KeyedAction<T extends MenuContext> extends ItemAction<T> {

    String getKey();
}
