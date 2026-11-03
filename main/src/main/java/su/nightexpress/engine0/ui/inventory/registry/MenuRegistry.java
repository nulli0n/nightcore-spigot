package su.nightexpress.engine0.ui.inventory.registry;

import java.util.function.Supplier;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine0.ui.inventory.Menu;
import su.nightexpress.engine0.ui.inventory.context.MenuContext;

@NullMarked
public interface MenuRegistry {

    void clear();

    @Nullable
    <T extends MenuContext> Menu<T> get(MenuKey<T> key);

    <T extends MenuContext> void register(MenuKey<T> key, Supplier<Menu<T>> supplier);

    <T extends MenuContext> void register(MenuKey<T> key, Menu<T> menu);

    <T extends MenuContext> void unregister(MenuKey<T> key);
}
