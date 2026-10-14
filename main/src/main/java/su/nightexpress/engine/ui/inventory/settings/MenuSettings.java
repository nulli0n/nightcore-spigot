package su.nightexpress.engine.ui.inventory.settings;

import org.bukkit.inventory.MenuType;
import org.jspecify.annotations.NullMarked;

@NullMarked
public interface MenuSettings {

    MenuType type();

    String title();

    int refreshInterval();
}
