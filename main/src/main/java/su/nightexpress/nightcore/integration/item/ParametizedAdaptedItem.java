package su.nightexpress.nightcore.integration.item;

import org.bukkit.inventory.ItemStack;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.nightcore.integration.item.data.ItemData;

@NullMarked
public final class ParametizedAdaptedItem<D extends ItemData> implements AdaptedItem {

    private final ItemProvider<D> provider;
    private final D               data;

    public ParametizedAdaptedItem(ItemProvider<D> provider, D data) {
        this.provider = provider;
        this.data = data;
    }

    public String getProviderId() {
        return this.provider.getId();
    }

    public ItemProvider<D> getProvider() {
        return this.provider;
    }

    public @NonNull D getData() {
        return this.data;
    }

    public int getAmount() {
        return this.data.amount();
    }

    @Override
    public @Nullable ItemStack createItem() {
        if (!this.provider.isAvailable()) {
            return null;
        }
        return this.provider.createItemStack(this.data).orElse(null);
    }

    public boolean isChildren(ItemStack itemStack) {
        if (itemStack.getType().isAir() || !this.provider.isAvailable()) {
            return false;
        }
        return this.provider.matches(itemStack, this.data);
    }

    public boolean isValid() {
        return this.provider.isAvailable() && this.provider.isValid(this.data);
    }
}
