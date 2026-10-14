package su.nightexpress.engine.ui.inventory.item;

import java.util.UUID;

import org.bukkit.Material;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.ui.inventory.action.ItemAction;
import su.nightexpress.engine.ui.inventory.action.ItemActions;
import su.nightexpress.engine.ui.inventory.condition.ItemConditions;
import su.nightexpress.engine.ui.inventory.context.MenuContext;
import su.nightexpress.nightcore.core.config.CoreLang;
import su.nightexpress.nightcore.util.BukkitThing;
import su.nightexpress.nightcore.util.bukkit.NightItem;

@NullMarked
public final class MenuItems {

    private MenuItems() {
    }

    // TODO Use new locale API

    public static <T extends MenuContext> ParsedMenuItem<T> back(ItemAction<T> action, int... slots) {
        MenuItem<T> menuItem = MenuItem.<T>button(NightItem.fromType(Material.SPECTRAL_ARROW)
            .localized(CoreLang.MENU_ICON_BACK)
            .hideAllComponents())
            .action(action)
            .slots(slots)
            .build();

        return new ParsedMenuItem<>("back", menuItem);
    }

    public static <T extends MenuContext> ParsedMenuItem<T> nextPage(int... slots) {
        MenuItem<T> menuItem = MenuItem.<T>button(NightItem.fromType(Material.ARROW)
            .localized(CoreLang.MENU_ICON_NEXT_PAGE)
            .hideAllComponents())
            .action(ItemActions.NEXT_PAGE)
            .condition(ItemConditions.NEXT_PAGE)
            .slots(slots)
            .build();

        return new ParsedMenuItem<>("next_page", menuItem);
    }

    public static <T extends MenuContext> ParsedMenuItem<T> previousPage(int... slots) {
        MenuItem<T> menuItem = MenuItem.<T>button(NightItem.fromType(Material.ARROW)
            .localized(CoreLang.MENU_ICON_PREVIOUS_PAGE)
            .hideAllComponents())
            .action(ItemActions.PREVIOUS_PAGE)
            .condition(ItemConditions.PREVIOUS_PAGE)
            .slots(slots)
            .build();

        return new ParsedMenuItem<>("previous_page", menuItem);
    }

    public static <T extends MenuContext> ParsedMenuItem<T> background(Material material, int... slots) {
        String id = BukkitThing.getValue(material) + "_" + UUID.randomUUID().toString().substring(0, 5);
        MenuItem<T> menuItem = MenuItem.<T>custom(NightItem.fromType(material)
            .hideAllComponents())
            .slots(slots)
            .build();

        return new ParsedMenuItem<>(id, menuItem);
    }
}
