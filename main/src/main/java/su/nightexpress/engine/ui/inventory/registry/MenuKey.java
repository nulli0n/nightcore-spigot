package su.nightexpress.engine.ui.inventory.registry;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.id.Identifier;
import su.nightexpress.engine.ui.inventory.context.MenuContext;

@NullMarked
public record MenuKey<T extends MenuContext>(Identifier id) {

    public static <T extends MenuContext> MenuKey<T> of(String id) {
        return new MenuKey<>(new Identifier(id));
    }
}
