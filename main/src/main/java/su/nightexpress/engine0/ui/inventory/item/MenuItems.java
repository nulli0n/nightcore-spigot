package su.nightexpress.engine0.ui.inventory.item;

import java.util.UUID;

import org.bukkit.Material;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.bukkit.itemstack.composite.CompositeItem;
import su.nightexpress.engine0.ui.inventory.action.ItemAction;
import su.nightexpress.engine0.ui.inventory.action.ItemActions;
import su.nightexpress.engine0.ui.inventory.condition.ItemConditions;
import su.nightexpress.engine0.ui.inventory.context.MenuContext;
import su.nightexpress.nightcore.core.config.EngineLang;
import su.nightexpress.nightcore.util.BukkitThing;

@NullMarked
public final class MenuItems {

    private MenuItems() {
    }

    public static <T extends MenuContext> ParsedMenuItem<T> back(ItemAction<T> action, int... slots) {
        MenuItem<T> menuItem = MenuItem.<T>button(CompositeItem.definition(Material.SPECTRAL_ARROW)
            .meta(meta -> meta
                .setNameLore(EngineLang.UI_GENERIC_BUTTON_BACK)
                .setHideComponents(true)
            )
            .build())
            .action(action)
            .slots(slots)
            .build();

        return new ParsedMenuItem<>("back", menuItem);
    }

    public static <T extends MenuContext> ParsedMenuItem<T> nextPage(int... slots) {
        MenuItem<T> menuItem = MenuItem.<T>button(CompositeItem.definition(Material.ARROW)
            .meta(meta -> meta
                .setNameLore(EngineLang.UI_GENERIC_BUTTON_NEXT_PAGE)
                .setHideComponents(true)
            )
            .build())
            .action(ItemActions.NEXT_PAGE)
            .condition(ItemConditions.NEXT_PAGE)
            .slots(slots)
            .build();

        return new ParsedMenuItem<>("next_page", menuItem);
    }

    public static <T extends MenuContext> ParsedMenuItem<T> previousPage(int... slots) {
        MenuItem<T> menuItem = MenuItem.<T>button(CompositeItem.definition(Material.ARROW)
            .meta(meta -> meta
                .setNameLore(EngineLang.UI_GENERIC_BUTTON_PREVIOUS_PAGE)
                .setHideComponents(true)
            )
            .build())
            .action(ItemActions.PREVIOUS_PAGE)
            .condition(ItemConditions.PREVIOUS_PAGE)
            .slots(slots)
            .build();

        return new ParsedMenuItem<>("previous_page", menuItem);
    }

    public static <T extends MenuContext> ParsedMenuItem<T> background(Material material, int... slots) {
        String id = BukkitThing.getValue(material) + "_" + UUID.randomUUID().toString().substring(0, 5);
        MenuItem<T> menuItem = MenuItem.<T>custom(CompositeItem.definition(material)
            .meta(meta -> meta
                .setHideTooltip(true)
            )
            .build())
            .slots(slots)
            .build();

        return new ParsedMenuItem<>(id, menuItem);
    }
}
