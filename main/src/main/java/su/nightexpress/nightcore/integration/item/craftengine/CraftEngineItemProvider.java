package su.nightexpress.nightcore.integration.item.craftengine;

import java.util.Optional;

import org.bukkit.inventory.ItemStack;
import org.jspecify.annotations.NullMarked;

import net.momirealms.craftengine.bukkit.api.CraftEngineItems;
import net.momirealms.craftengine.bukkit.item.BukkitItemDefinition;
import net.momirealms.craftengine.core.util.Key;
import su.nightexpress.nightcore.integration.item.AbstractIdentifiableProvider;
import su.nightexpress.nightcore.integration.item.ItemProviderKeys;
import su.nightexpress.nightcore.integration.item.data.ItemIdData;
import su.nightexpress.nightcore.util.Plugins;

@NullMarked
public class CraftEngineItemProvider extends AbstractIdentifiableProvider {

    @Override
    public boolean isProducedBy(ItemStack itemStack) {
        return CraftEngineItems.isCustomItem(itemStack);
    }

    @Override
    public String getId() {
        return ItemProviderKeys.CRAFT_ENGINE;
    }

    @Override
    public boolean isAvailable() {
        return Plugins.isInstalled("CraftEngine");
    }

    @Override
    public Optional<ItemStack> createItemStack(ItemIdData data) {
        BukkitItemDefinition customItem = CraftEngineItems.byId(Key.of(data.itemId()));
        if (customItem != null) {
            ItemStack stack = customItem.buildBukkitItem();
            stack.setAmount(data.amount());
            return Optional.of(stack);
        }

        return Optional.empty();
    }

    @Override
    public Optional<ItemIdData> extractData(ItemStack itemStack) {
        Key itemId = CraftEngineItems.getCustomItemId(itemStack);
        if (itemId != null) {
            return Optional.of(new ItemIdData(itemId.asString(), itemStack.getAmount()));
        }
        return Optional.empty();
    }

    @Override
    public boolean isValid(ItemIdData data) {
        return CraftEngineItems.byId(Key.of(data.itemId())) != null;
    }

    @Override
    public boolean matches(ItemStack itemStack, ItemIdData data) {
        Key itemId = CraftEngineItems.getCustomItemId(itemStack);
        return itemId != null && itemId.asString().equalsIgnoreCase(data.itemId());
    }

}
