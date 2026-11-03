package su.nightexpress.engine0.ui.inventory;

import java.nio.file.Path;
import java.util.List;
import java.util.Map;

import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryView;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.ui.inventory.context.MenuContext;
import su.nightexpress.engine0.ui.inventory.item.ItemType;
import su.nightexpress.engine0.ui.inventory.item.MenuItem;
import su.nightexpress.engine0.ui.inventory.settings.MenuSettings;
import su.nightexpress.engine0.ui.inventory.viewer.InventoryViewer;
import su.nightexpress.engine0.ui.inventory.viewer.ViewerContext;
import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.util.bridge.wrapper.NightComponent;

@NullMarked
public interface Menu<T extends MenuContext> {

    void initialize();

    void loadAndInitialize(Path filePath);

    void onPrepare(ViewerContext<T> context, InventoryView view, Inventory inventory,
                   List<MenuItem<T>> items);

    void onReady(ViewerContext<T> context, InventoryView view, Inventory inventory);

    boolean shouldCancelClick(InventoryViewer<T> viewer, InventoryClickEvent event);

    void onLoad(FileConfig config);

    void onClick(ViewerContext<T> context, InventoryClickEvent event);

    void onDrag(ViewerContext<T> context, InventoryDragEvent event);

    void onClose(ViewerContext<T> context, InventoryCloseEvent event);

    MenuSettings getDefaultSettings();

    MenuSettings getSettings();

    void setSettings(MenuSettings settings);

    NightComponent getTitle(ViewerContext<T> context);

    MenuDataRegistry<T> getDataRegistry();

    List<MenuItem<T>> getItemsToDisplay();

    Map<ItemType, Map<String, MenuItem<T>>> getDefaultButtons();

    Map<ItemType, Map<String, MenuItem<T>>> getParsedButtons();
}
