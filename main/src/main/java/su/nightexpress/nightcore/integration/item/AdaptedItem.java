package su.nightexpress.nightcore.integration.item;

import org.bukkit.inventory.ItemStack;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.bukkit.itemstack.ItemStackTemplate;
import su.nightexpress.nightcore.integration.item.data.ItemData;

@NullMarked
public interface AdaptedItem extends ItemStackTemplate {

    /**
     * Returns the unique identifier of the item provider associated with this adapted item.
     * 
     * @return the unique identifier of the item provider
     */
    String getProviderId();

    /**
     * Returns the item provider associated with this adapted item.
     * 
     * @return the item provider
     */
    ItemProvider<?> getProvider();

    /**
     * Returns the data associated with this adapted item.
     * 
     * @return the item data
     */
    ItemData getData();

    /**
     * Returns the amount of items in this adapted item.
     * 
     * @return the item amount
     */
    int getAmount();

    /**
     * Checks whether the given ItemStack is a child of this adapted item.
     * 
     * @param itemStack the ItemStack to check
     * @return true if the ItemStack is a child, false otherwise
     */
    boolean isChildren(ItemStack itemStack);

    /**
     * Checks whether this adapted item is valid.
     * 
     * @return true if the adapted item is valid, false otherwise
     */
    boolean isValid();
}