package su.nightexpress.engine0.bukkit.itemstack;

import java.util.Optional;

import org.bukkit.inventory.ItemStack;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

@NullMarked
public interface ItemStackTemplate {

    static ItemStackTemplate of(ItemStack stack) {
        ItemStack copy = new ItemStack(stack);
        return () -> new ItemStack(copy);
    }

    @Nullable
    ItemStack createItem();

    default Optional<ItemStack> createOptional() {
        return Optional.ofNullable(this.createItem());
    }
}
