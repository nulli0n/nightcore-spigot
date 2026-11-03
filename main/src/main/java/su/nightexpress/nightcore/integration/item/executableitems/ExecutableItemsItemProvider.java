package su.nightexpress.nightcore.integration.item.executableitems;

import java.util.Optional;

import org.bukkit.inventory.ItemStack;
import org.jspecify.annotations.NullMarked;

import com.ssomar.score.api.executableitems.ExecutableItemsAPI;
import com.ssomar.score.api.executableitems.config.ExecutableItemInterface;

import su.nightexpress.nightcore.integration.item.AbstractIdentifiableProvider;
import su.nightexpress.nightcore.integration.item.ItemProviderKeys;
import su.nightexpress.nightcore.integration.item.data.ItemIdData;
import su.nightexpress.nightcore.util.Plugins;

@NullMarked
public class ExecutableItemsItemProvider extends AbstractIdentifiableProvider {

    @Override
    public String getId() {
        return ItemProviderKeys.EXECUTABLE_ITEMS;
    }

    @Override
    public boolean isAvailable() {
        return Plugins.isInstalled("ExecutableItems");
    }

    @Override
    public boolean isProducedBy(ItemStack itemStack) {
        return ExecutableItemsAPI.getExecutableItemsManager()
            .getExecutableItem(itemStack)
            .isPresent();
    }

    @Override
    public Optional<ItemIdData> extractData(ItemStack itemStack) {
        String itemId = ExecutableItemsAPI.getExecutableItemsManager()
            .getExecutableItem(itemStack)
            .map(ExecutableItemInterface::getId)
            .orElse(null);

        if (itemId == null) {
            return Optional.empty();
        }

        return Optional.of(new ItemIdData(itemId, itemStack.getAmount()));
    }

    @Override
    public Optional<ItemStack> createItemStack(ItemIdData data) {
        ExecutableItemInterface itemInterface = ExecutableItemsAPI.getExecutableItemsManager()
            .getExecutableItem(data.itemId())
            .orElse(null);
        if (itemInterface == null) {
            return Optional.empty();
        }

        return Optional.of(itemInterface.buildItem(data.amount(), Optional.empty()));
    }

    @Override
    public boolean isValid(ItemIdData data) {
        return ExecutableItemsAPI.getExecutableItemsManager().isValidID(data.itemId());
    }

    @Override
    public boolean matches(ItemStack itemStack, ItemIdData data) {
        ExecutableItemInterface itemInterface = ExecutableItemsAPI.getExecutableItemsManager()
            .getExecutableItem(itemStack)
            .orElse(null);
        return itemInterface != null && itemInterface.getId().equalsIgnoreCase(data.itemId());
    }
}
