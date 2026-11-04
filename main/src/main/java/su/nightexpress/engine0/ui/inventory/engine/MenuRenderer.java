package su.nightexpress.engine0.ui.inventory.engine;

import java.util.List;

import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.ItemStack;

import su.nightexpress.engine0.bukkit.itemstack.ItemStackTemplate;
import su.nightexpress.engine0.ui.inventory.Menu;
import su.nightexpress.engine0.ui.inventory.context.MenuContext;
import su.nightexpress.engine0.ui.inventory.display.DisplayModifier;
import su.nightexpress.engine0.ui.inventory.item.ItemRenderContext;
import su.nightexpress.engine0.ui.inventory.item.MenuItem;
import su.nightexpress.engine0.ui.inventory.viewer.InventoryViewer;
import su.nightexpress.engine0.ui.inventory.viewer.ViewerContext;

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

        if (context.isCloseRequested()) return;

        menuItems.forEach(menuItem -> {
            if (!menuItem.isVisibleFor(viewer, context)) return;

            ItemStackTemplate item = menuItem.getIcon();
            ItemStack itemStack = item.createItem();
            if (itemStack == null) return;

            DisplayModifier<? super T> modifier = menuItem.getDisplayModifier();
            if (modifier != null) {
                ItemRenderContext renderContext = new ItemRenderContext(itemStack);
                modifier.modify(context, renderContext);
                itemStack = renderContext.complete();
            }

            for (int slot : menuItem.getSlots()) {
                if (slot < 0 || slot >= inventory.getSize()) continue;
                inventory.setItem(slot, itemStack);

                context.addToDisplay(slot, menuItem);
            }
        });

        menu.onReady(context, view, inventory);
    }
}
