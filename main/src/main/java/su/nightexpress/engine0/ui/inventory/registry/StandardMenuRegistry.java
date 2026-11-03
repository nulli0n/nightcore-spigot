package su.nightexpress.engine0.ui.inventory.registry;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine0.ui.inventory.Menu;
import su.nightexpress.engine0.ui.inventory.context.MenuContext;

@NullMarked
public class StandardMenuRegistry implements MenuRegistry {

    private final Map<MenuKey<?>, Menu<?>> byKey;

    public StandardMenuRegistry() {
        this.byKey = new HashMap<>();
    }

    @Override
    public void clear() {
        this.byKey.clear();
    }

    @SuppressWarnings("unchecked")
    @Override
    public <T extends MenuContext> @Nullable Menu<T> get(MenuKey<T> key) {
        return (Menu<T>) this.byKey.get(key);
    }

    @Override
    public <T extends MenuContext> void register(MenuKey<T> key, Supplier<Menu<T>> supplier) {
        this.register(key, supplier.get());
    }

    @Override
    public <T extends MenuContext> void register(MenuKey<T> key, Menu<T> menu) {
        this.byKey.put(key, menu);
    }

    @Override
    public <T extends MenuContext> void unregister(MenuKey<T> key) {
        this.byKey.remove(key);
    }
}
