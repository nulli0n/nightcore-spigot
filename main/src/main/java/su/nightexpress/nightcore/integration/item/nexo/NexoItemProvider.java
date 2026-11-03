package su.nightexpress.nightcore.integration.item.nexo;

import java.util.Optional;

import org.bukkit.inventory.ItemStack;
import org.jspecify.annotations.NullMarked;

import com.nexomc.nexo.api.NexoItems;
import com.nexomc.nexo.items.ItemBuilder;

import su.nightexpress.nightcore.integration.item.AbstractIdentifiableProvider;
import su.nightexpress.nightcore.integration.item.ItemProviderKeys;
import su.nightexpress.nightcore.integration.item.data.ItemIdData;
import su.nightexpress.nightcore.util.Plugins;

@NullMarked
public class NexoItemProvider extends AbstractIdentifiableProvider {

    @Override
    public String getId() {
        return ItemProviderKeys.NEXO;
    }

    @Override
    public boolean isAvailable() {
        return Plugins.isInstalled("nexo");
    }

    @Override
    public boolean isProducedBy(ItemStack itemStack) {
        return NexoItems.idFromItem(itemStack) != null;
    }

    @Override
    public Optional<ItemIdData> extractData(ItemStack itemStack) {
        String itemId = NexoItems.idFromItem(itemStack);
        int amount = itemStack.getAmount();

        return itemId != null ? Optional.of(new ItemIdData(itemId, amount)) : Optional.empty();
    }

    @Override
    public Optional<ItemStack> createItemStack(ItemIdData data) {
        ItemBuilder builder = NexoItems.itemFromId(data.itemId());
        if (builder != null) {
            ItemStack itemStack = builder.build();
            itemStack.setAmount(data.amount());
            return Optional.of(itemStack);
        }

        return Optional.empty();
    }

    @Override
    public boolean isValid(ItemIdData data) {
        return NexoItems.exists(data.itemId());
    }

    @Override
    public boolean matches(ItemStack itemStack, ItemIdData data) {
        String itemId = NexoItems.idFromItem(itemStack);
        return itemId != null && itemId.equalsIgnoreCase(data.itemId());
    }
}
