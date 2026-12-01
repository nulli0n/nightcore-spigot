package su.nightexpress.engine0.ui;

import org.bukkit.entity.Player;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine0.action.ActionResult;
import su.nightexpress.engine0.service.PluginAPI;
import su.nightexpress.engine0.ui.inventory.Menu;
import su.nightexpress.engine0.ui.inventory.context.MenuContext;
import su.nightexpress.engine0.ui.inventory.registry.MenuKey;
import su.nightexpress.engine0.ui.inventory.viewer.InventoryViewer;
import su.nightexpress.nightcore.ui.dialog.wrap.Dialog;
import su.nightexpress.nightcore.ui.dialog.wrap.DialogKey;

@NullMarked
public interface CoreUIService extends PluginAPI {

    <T> void registerDialog(DialogKey<T> key, Dialog<T> dialog);

    <T extends MenuContext> void registerMenu(MenuKey<T> key, Menu<T> menu);

    <T extends MenuContext> void unregisterMenu(MenuKey<T> key);

    <T extends MenuContext> void closeForAll(MenuKey<T> key);

    <T extends MenuContext> ActionResult openMenu(Player player, MenuKey<T> key, T context);

    <T extends MenuContext> ActionResult openMenu(Player player, Menu<T> menu, T context);

    ActionResult refreshMenu(Player player);

    <T extends MenuContext> ActionResult refreshMenu(InventoryViewer<T> viewer);

    <T> ActionResult showDialog(Player player, DialogKey<T> key, T context, @Nullable Runnable callback);
}
