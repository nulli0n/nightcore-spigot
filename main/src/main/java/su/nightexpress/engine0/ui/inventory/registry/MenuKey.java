package su.nightexpress.engine0.ui.inventory.registry;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.id.Identifier;
import su.nightexpress.engine0.ui.inventory.context.MenuContext;

@NullMarked
public record MenuKey<T extends MenuContext>(Identifier id) {

    public static <T extends MenuContext> MenuKey<T> of(String id) {
        return new MenuKey<>(new Identifier(id));
    }
}
