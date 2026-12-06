package su.nightexpress.engine.ui.inventory.item;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.ui.inventory.context.MenuContext;

@NullMarked
public record ParsedMenuItem<T extends MenuContext>(String id, MenuItem<T> menuItem) {

}
