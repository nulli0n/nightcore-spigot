package su.nightexpress.nightcore.core;

import java.util.HashSet;
import java.util.function.Supplier;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.nightcore.NightCore;
import su.nightexpress.nightcore.configuration.codec.ConfigCodecs;
import su.nightexpress.nightcore.core.listener.CoreListener;
import su.nightexpress.nightcore.dialog.Dialog;
import su.nightexpress.nightcore.dialog.DialogListener;
import su.nightexpress.nightcore.integration.item.AdaptedItem;
import su.nightexpress.nightcore.integration.item.ItemBridge;
import su.nightexpress.nightcore.integration.item.ItemBridgeProvider;
import su.nightexpress.nightcore.integration.item.ItemProvider;
import su.nightexpress.nightcore.integration.item.bukkit.BukkitItemProvider;
import su.nightexpress.nightcore.integration.item.codec.AdaptedItemCodec;
import su.nightexpress.nightcore.integration.item.craftengine.CraftEngineItemProvider;
import su.nightexpress.nightcore.integration.item.data.ItemData;
import su.nightexpress.nightcore.integration.item.data.ItemIdData;
import su.nightexpress.nightcore.integration.item.data.ItemSnbtData;
import su.nightexpress.nightcore.integration.item.data.codec.ItemIdDataCodec;
import su.nightexpress.nightcore.integration.item.data.codec.ItemSnbtDataCodec;
import su.nightexpress.nightcore.integration.item.excellentcrates.ECratesItemContext;
import su.nightexpress.nightcore.integration.item.excellentcrates.ExcellentCratesProvider;
import su.nightexpress.nightcore.integration.item.excellentcrates.codec.ECratesItemContextCodec;
import su.nightexpress.nightcore.integration.item.executableitems.ExecutableItemsItemProvider;
import su.nightexpress.nightcore.integration.item.itemsadder.ItemsAdderItemProvider;
import su.nightexpress.nightcore.integration.item.mmoitems.MMOItemsItemProvider;
import su.nightexpress.nightcore.integration.item.nexo.NexoItemProvider;
import su.nightexpress.nightcore.integration.item.oraxen.OraxenItemProvider;
import su.nightexpress.nightcore.integration.permission.PermissionBridge;
import su.nightexpress.nightcore.integration.permission.PermissionPlugins;
import su.nightexpress.nightcore.integration.permission.PermissionProvider;
import su.nightexpress.nightcore.integration.permission.impl.LuckPermissionProvider;
import su.nightexpress.nightcore.integration.permission.impl.VaultPermissionProvider;
import su.nightexpress.nightcore.manager.AbstractManager;
import su.nightexpress.nightcore.menu.MenuListener;
import su.nightexpress.nightcore.menu.impl.AbstractMenu;
import su.nightexpress.nightcore.ui.UIListener;
import su.nightexpress.nightcore.ui.dialog.DialogManager;
import su.nightexpress.nightcore.ui.menu.Menu;
import su.nightexpress.nightcore.ui.menu.MenuRegistry;
import su.nightexpress.nightcore.ui.menu.MenuViewer;
import su.nightexpress.nightcore.util.Plugins;
import su.nightexpress.nightcore.util.profile.CachedProfile;
import su.nightexpress.nightcore.util.profile.PlayerProfiles;

@NullMarked
public class CoreManager extends AbstractManager<NightCore> {

    public CoreManager(NightCore core) {
        super(core);
    }

    @Override
    protected void onLoad() {
        ItemBridge.setProvider(new ItemBridgeProvider());

        this.loadPermissionIntegrations();
        this.loadItemIntegrations();

        this.addListener(new CoreListener(this.plugin));
        this.addListener(new DialogListener(this.plugin));
        this.addListener(new MenuListener(this.plugin));
        this.addListener(new UIListener(this.plugin));

        this.addTask(this::tickMenusAndDialogs, 1);
        this.addAsyncTask(PlayerProfiles::purgeProfiles, CoreConfig.PROFILE_PURGE_INTERVAL.get());
        this.addAsyncTask(this::updateProfiles, CoreConfig.PROFILE_UPDATE_INTERVAL.get());
    }

    @Override
    protected void onShutdown() {
        Dialog.shutdown();
        DialogManager.shutdown();

        ItemBridge.get().unregisterAllProviders();
        PermissionBridge.unregisterAll();
    }

    private void loadPermissionIntegrations() {
        if (Plugins.isInstalled(PermissionPlugins.LUCK_PERMS)) {
            this.registerPermissionProvider(new LuckPermissionProvider());
        }
        else if (Plugins.isInstalled(PermissionPlugins.VAULT)) {
            this.registerPermissionProvider(new VaultPermissionProvider());
        }
    }

    private void registerPermissionProvider(PermissionProvider provider) {
        PermissionBridge.register(provider);
        this.plugin.info("Registered permissions provider: " + provider.getName());
    }

    private void loadItemIntegrations() {
        ConfigCodecs.register(ItemSnbtData.class, ItemSnbtDataCodec.INSTANCE);
        ConfigCodecs.register(ItemIdData.class, ItemIdDataCodec.INSTANCE);
        ConfigCodecs.register(AdaptedItem.class, AdaptedItemCodec.INSTANCE);

        ItemBridge.get().register(BukkitItemProvider.INSTANCE);

        this.registerForPlugin("ExecutableItems", ExecutableItemsItemProvider::new);
        this.registerForPlugin("ItemsAdder", ItemsAdderItemProvider::new);
        this.registerForPlugin("MMOItems", MMOItemsItemProvider::new);
        this.registerForPlugin("nexo", NexoItemProvider::new);
        this.registerForPlugin("Oraxen", OraxenItemProvider::new);
        this.registerForPlugin("CraftEngine", CraftEngineItemProvider::new);

        Plugins.ifInstalled("ExcellentCrates", () -> {
            ConfigCodecs.register(ECratesItemContext.class, ECratesItemContextCodec.INSTANCE);
            this.registerItemProvider(new ExcellentCratesProvider());
        });
    }

    private <D extends ItemData> boolean registerForPlugin(String pluginName, Supplier<ItemProvider<D>> supplier) {
        if (!Plugins.isInstalled(pluginName)) return false;

        return this.registerItemProvider(supplier.get());
    }

    private <D extends ItemData> boolean registerItemProvider(ItemProvider<D> provider) {
        String name = provider.getId();
        if (CoreConfig.ITEMS_DISABLED_PROVIDERS.get().contains(name)) {
            return false;
        }

        ItemBridge.get().register(provider);
        this.plugin.info("Registered item provider: '" + name + "'.");
        return true;
    }

    @Deprecated
    private void updateProfiles() {
        CachedProfile.updateCandidates(CoreConfig.PROFILE_UPDATE_AMOUNT.get());
    }

    private void tickMenusAndDialogs() {
        this.tickDialogs();
        this.tickMenus();
    }

    @Deprecated
    private void tickDialogs() {
        Dialog.checkTimeOut();
        DialogManager.tickDialogs();
    }

    private void tickMenus() {
        new HashSet<>(AbstractMenu.PLAYER_MENUS.values()).forEach(menu -> {
            if (menu.getOptions().isReadyToRefresh()) {
                menu.flush();
                menu.getOptions().setLastAutoRefresh(System.currentTimeMillis());
            }
        });
        MenuRegistry.getViewers().stream().map(MenuViewer::getMenu).distinct().forEach(Menu::tick);
    }
}
