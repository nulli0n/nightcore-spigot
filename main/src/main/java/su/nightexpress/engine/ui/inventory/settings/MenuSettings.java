package su.nightexpress.engine.ui.inventory.settings;

import org.bukkit.inventory.MenuType;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.text.StringReference;

@NullMarked
public interface MenuSettings {

    MenuType type();

    StringReference title();

    int refreshInterval();

    default String resolveTitle() {
        return this.title().get();
    }
}
