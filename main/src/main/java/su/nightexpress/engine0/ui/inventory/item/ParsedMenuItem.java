package su.nightexpress.engine0.ui.inventory.item;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.ui.inventory.context.MenuContext;

@NullMarked
public record ParsedMenuItem<T extends MenuContext>(String id, MenuItem<T> menuItem) {

}
