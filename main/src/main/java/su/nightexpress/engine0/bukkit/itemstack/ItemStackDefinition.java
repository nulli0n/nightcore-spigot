package su.nightexpress.engine0.bukkit.itemstack;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.nightcore.integration.item.data.ItemData;

@NullMarked
public class ItemStackDefinition implements ItemStackTemplate, ItemData {

    private final Material material;
    private final int      amount;

    public ItemStackDefinition(Material material, int amount) {
        if (!material.isItem()) {
            throw new IllegalArgumentException("Material must be an item");
        }
        this.material = material;
        this.amount = amount;
    }

    public static ItemStackDefinition of(Material material, int amount) {
        return new ItemStackDefinition(material, amount);
    }

    public static ItemStackDefinition of(Material material) {
        return new ItemStackDefinition(material, 1);
    }

    public static ItemStackDefinition of(ItemStack stack) {
        return new ItemStackDefinition(stack.getType(), stack.getAmount());
    }

    public Material getMaterial() {
        return this.material;
    }

    @Override
    public int amount() {
        return this.getAmount();
    }

    public int getAmount() {
        return this.amount;
    }

    @Override
    public @Nullable ItemStack createItem() {
        return new ItemStack(this.material, this.amount);
    }
}
