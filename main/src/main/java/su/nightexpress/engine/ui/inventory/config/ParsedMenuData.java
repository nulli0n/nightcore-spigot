package su.nightexpress.engine.ui.inventory.config;

import java.util.Map;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.ui.inventory.context.MenuContext;
import su.nightexpress.engine.ui.inventory.item.ItemType;
import su.nightexpress.engine.ui.inventory.item.MenuItem;
import su.nightexpress.engine.ui.inventory.settings.MenuSettings;

@NullMarked
public record ParsedMenuData<T extends MenuContext>(MenuSettings settings,
                                                    Map<ItemType, Map<String, MenuItem<T>>> buttons) {

}
