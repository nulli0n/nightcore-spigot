package su.nightexpress.nightcore.integration.item;

import org.bukkit.inventory.ItemStack;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine0.bukkit.itemstack.ItemStackTemplate;
import su.nightexpress.nightcore.integration.item.data.ItemData;

@NullMarked
public final class AdaptedItem implements ItemStackTemplate {

    private final TypedEntry<?> entry;

    private AdaptedItem(TypedEntry<?> entry) {
        this.entry = entry;
    }

    public static <D extends ItemData> AdaptedItem of(ItemProvider<D> provider, D data) {
        return new AdaptedItem(new TypedEntry<>(provider, data));
    }

    public String getProviderId() {
        return this.entry.provider().getId();
    }

    public ItemProvider<?> getProvider() {
        return this.entry.provider();
    }

    public ItemData getData() {
        return this.entry.data();
    }

    public int getAmount() {
        return this.entry.data().amount();
    }

    @Override
    public @Nullable ItemStack createItem() {
        return this.entry.createItem();
    }

    @Deprecated
    /**
     * @deprecated Use {@link #matches(ItemStack)} instead.
     */
    public boolean isChildren(ItemStack itemStack) {
        return this.matches(itemStack);
    }

    public boolean matches(ItemStack itemStack) {
        return this.entry.matches(itemStack);
    }

    public boolean isValid() {
        return this.entry.isValid();
    }

    public TypedEntry<?> getTypedEntry() {
        return this.entry;
    }

    /**
     * Internal carrier of type <D>, linking the provider and its data without type erasure.
     * Ensures type safety when creating AdaptedItem instances and interacting with the underlying provider and data.
     */
    public record TypedEntry<D extends ItemData>(ItemProvider<D> provider, D data) {

        @Nullable
        ItemStack createItem() {
            if (!this.provider.isAvailable()) {
                return null;
            }
            return this.provider.createItemStack(this.data).orElse(null);
        }

        boolean matches(ItemStack itemStack) {
            if (itemStack.getType().isAir() || !this.provider.isAvailable()) {
                return false;
            }
            return this.provider.matches(itemStack, this.data);
        }

        boolean isValid() {
            return this.provider.isAvailable() && this.provider.isValid(this.data);
        }
    }
}