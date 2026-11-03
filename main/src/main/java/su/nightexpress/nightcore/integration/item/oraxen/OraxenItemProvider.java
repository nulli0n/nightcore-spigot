package su.nightexpress.nightcore.integration.item.oraxen;

import java.util.Optional;

import org.bukkit.inventory.ItemStack;
import org.jspecify.annotations.NullMarked;

import io.th0rgal.oraxen.api.OraxenItems;
import io.th0rgal.oraxen.items.ItemBuilder;
import su.nightexpress.nightcore.integration.item.AbstractIdentifiableProvider;
import su.nightexpress.nightcore.integration.item.ItemProviderKeys;
import su.nightexpress.nightcore.integration.item.data.ItemIdData;
import su.nightexpress.nightcore.util.Plugins;

@NullMarked
public class OraxenItemProvider extends AbstractIdentifiableProvider {

    @Override
    public String getId() {
        return ItemProviderKeys.ORAXEN;
    }

    @Override
    public boolean isProducedBy(ItemStack itemStack) {
        return OraxenItems.getIdByItem(itemStack) != null;
    }

    @Override
    public boolean isAvailable() {
        return Plugins.isInstalled("Oraxen");
    }

    @Override
    public Optional<ItemIdData> extractData(ItemStack itemStack) {
        String itemId = OraxenItems.getIdByItem(itemStack);
        if (itemId != null) {
            return Optional.of(new ItemIdData(itemId, itemStack.getAmount()));
        }
        return Optional.empty();
    }

    @Override
    public Optional<ItemStack> createItemStack(ItemIdData data) {
        ItemBuilder builder = OraxenItems.getItemById(data.itemId());
        if (builder != null) {
            builder.setAmount(data.amount());
            return Optional.of(builder.build());
        }
        return Optional.empty();
    }

    @Override
    public boolean isValid(ItemIdData data) {
        return OraxenItems.exists(data.itemId());
    }

    @Override
    public boolean matches(ItemStack itemStack, ItemIdData data) {
        String itemId = OraxenItems.getIdByItem(itemStack);
        return itemId != null && itemId.equalsIgnoreCase(data.itemId());
    }
}
