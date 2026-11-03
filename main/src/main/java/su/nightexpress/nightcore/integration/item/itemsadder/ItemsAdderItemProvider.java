package su.nightexpress.nightcore.integration.item.itemsadder;

import java.util.Optional;

import org.bukkit.inventory.ItemStack;
import org.jspecify.annotations.NullMarked;

import dev.lone.itemsadder.api.CustomStack;
import su.nightexpress.nightcore.integration.item.AbstractIdentifiableProvider;
import su.nightexpress.nightcore.integration.item.ItemProviderKeys;
import su.nightexpress.nightcore.integration.item.data.ItemIdData;
import su.nightexpress.nightcore.util.Plugins;

@NullMarked
public class ItemsAdderItemProvider extends AbstractIdentifiableProvider {

    @Override
    public String getId() {
        return ItemProviderKeys.ITEMS_ADDER;
    }

    @Override
    public boolean isAvailable() {
        return Plugins.isInstalled("ItemsAdder");
    }

    @Override
    public boolean isProducedBy(ItemStack itemStack) {
        return CustomStack.byItemStack(itemStack) != null;
    }

    @Override
    public Optional<ItemIdData> extractData(ItemStack itemStack) {
        CustomStack customStack = CustomStack.byItemStack(itemStack);
        if (customStack == null) {
            return Optional.empty();
        }
        return Optional.of(new ItemIdData(customStack.getNamespacedID(), itemStack.getAmount()));
    }

    @Override
    public Optional<ItemStack> createItemStack(ItemIdData data) {
        CustomStack stack = CustomStack.getInstance(data.itemId());
        if (stack == null) {
            return Optional.empty();
        }
        ItemStack itemStack = stack.getItemStack();
        itemStack.setAmount(data.amount());
        return Optional.of(itemStack);
    }

    @Override
    public boolean matches(ItemStack itemStack, ItemIdData data) {
        CustomStack stack = CustomStack.byItemStack(itemStack);
        return stack != null && stack.getNamespacedID().equalsIgnoreCase(data.itemId());
    }

    @Override
    public boolean isValid(ItemIdData data) {
        return CustomStack.isInRegistry(data.itemId());
    }
}
