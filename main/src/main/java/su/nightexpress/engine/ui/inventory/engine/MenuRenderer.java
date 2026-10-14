package su.nightexpress.engine.ui.inventory.engine;

import java.util.List;

import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.ItemStack;

import su.nightexpress.engine.ui.inventory.Menu;
import su.nightexpress.engine.ui.inventory.context.MenuContext;
import su.nightexpress.engine.ui.inventory.item.MenuItem;
import su.nightexpress.engine.ui.inventory.viewer.InventoryViewer;
import su.nightexpress.engine.ui.inventory.viewer.ViewerContext;
import su.nightexpress.nightcore.util.bukkit.NightItem;

public class MenuRenderer {

    public <T extends MenuContext> void render(InventoryViewer<T> viewer) {
        ViewerContext<T> context = viewer.getContext();
        Menu<T> menu = context.getMenu();
        InventoryView view = viewer.getView();
        Inventory inventory = view.getTopInventory();

        context.clearDisplay();
        inventory.clear();

        List<MenuItem<T>> menuItems = menu.getItemsToDisplay();

        menu.onPrepare(context, view, inventory, menuItems);

        menuItems.forEach(menuItem -> {
            if (!menuItem.isVisibleFor(viewer, context)) return;

            NightItem icon = menuItem.getIcon();

            menuItem.modifyDisplay(context, icon);

            ItemStack itemStack = icon.getItemStack();

            for (int slot : menuItem.getSlots()) {
                if (slot < 0 || slot >= inventory.getSize()) continue;
                inventory.setItem(slot, itemStack);

                context.addToDisplay(slot, menuItem);
            }
        });

        menu.onReady(context, view, inventory);
    }
}
