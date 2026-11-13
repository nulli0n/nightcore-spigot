package su.nightexpress.engine0.ui;

import org.bukkit.entity.Player;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine0.action.ActionResult;
import su.nightexpress.engine0.ui.inventory.Menu;
import su.nightexpress.engine0.ui.inventory.context.MenuContext;
import su.nightexpress.engine0.ui.inventory.engine.MenuEngine;
import su.nightexpress.engine0.ui.inventory.registry.MenuKey;
import su.nightexpress.engine0.ui.inventory.registry.MenuRegistry;
import su.nightexpress.engine0.ui.inventory.viewer.InventoryViewer;
import su.nightexpress.engine0.ui.inventory.viewer.ViewerContext;
import su.nightexpress.nightcore.core.config.EngineLang;
import su.nightexpress.nightcore.ui.dialog.wrap.Dialog;
import su.nightexpress.nightcore.ui.dialog.wrap.DialogKey;
import su.nightexpress.nightcore.ui.dialog.wrap.DialogRegistry;
import su.nightexpress.nightcore.util.placeholder.CommonPlaceholders;

@NullMarked
public class StandardCoreUIService implements CoreUIService {

    private final MenuRegistry   menus;
    private final MenuEngine     menuEngine;
    private final DialogRegistry dialogs;

    public StandardCoreUIService(MenuRegistry menus, MenuEngine menuEngine, DialogRegistry dialogs) {
        this.menus = menus;
        this.menuEngine = menuEngine;
        this.dialogs = dialogs;
    }

    @Override
    public <T> void registerDialog(DialogKey<T> key, Dialog<T> dialog) {
        this.dialogs.register(key, dialog);
    }

    @Override
    public <T extends MenuContext> void registerMenu(MenuKey<T> key, Menu<T> menu) {
        this.menus.register(key, menu);
    }

    @Override
    public <T extends MenuContext> void closeForAll(MenuKey<T> key) {
        this.menuEngine.closeForAll(key);
    }

    @Override
    public <T extends MenuContext> void unregisterMenu(MenuKey<T> key) {
        this.closeForAll(key);
        this.menus.unregister(key);
    }

    @Override
    public <T extends MenuContext> ActionResult openMenu(Player player, MenuKey<T> key, T context) {
        return this.menuEngine.openMenu(player, key, context);
    }

    @Override
    public <T extends MenuContext> ActionResult openMenu(Player player, Menu<T> menu, T context) {
        return this.menuEngine.openMenu(player, menu, context);
    }

    @Override
    public <T extends MenuContext> ActionResult refreshMenu(InventoryViewer<T> viewer) {
        ViewerContext<T> ctx = viewer.getContext();
        return this.openMenu(viewer.getPlayer(), ctx.getMenu(), ctx.getMenuContext());
    }

    @Override
    public <T> ActionResult showDialog(Player player, DialogKey<T> key, T context, @Nullable Runnable callback) {
        if (!this.dialogs.show(player, key, context, callback)) {
            return ActionResult.fail(EngineLang.MESSAGE_UI_DIALOG_NOT_FOUND, ctx -> ctx
                .with(CommonPlaceholders.GENERIC_VALUE, key::id)
            );
        }

        return ActionResult.ok();
    }
}
