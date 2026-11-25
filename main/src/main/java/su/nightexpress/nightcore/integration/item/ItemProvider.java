package su.nightexpress.nightcore.integration.item;

import java.util.Optional;

import org.bukkit.inventory.ItemStack;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.nightcore.configuration.codec.ConfigCodec;
import su.nightexpress.nightcore.integration.item.data.ItemData;

@NullMarked
public interface ItemProvider<D extends ItemData> {

    /**
     * Returns the unique identifier of this item provider.
     * 
     * @return the unique identifier of this item provider
     */
    String getId();

    /**
     * Checks whether this item provider is currently available.
     * 
     * @return true if the item provider is available, false otherwise
     */
    boolean isAvailable();

    /**
     * Returns the class type of the data associated with this item provider.
     * 
     * @return the class type of the data
     */
    Class<D> getDataType();

    /**
     * Returns the codec used for encoding and decoding the data associated with this item provider.
     * 
     * @return the data codec
     */
    ConfigCodec<D> getDataCodec();

    /**
     * Checks whether this item provider has the given unique identifier.
     * 
     * @param id the unique identifier to check
     * @return true if the item provider has the given identifier, false otherwise
     */
    default boolean is(String id) {
        return getId().equalsIgnoreCase(id);
    }

    /**
     * Checks whether the given ItemStack is produced by this item provider.
     * 
     * @deprecated Use {@link #canHandle(ItemStack)} instead to check if this item provider can handle the given
     *             ItemStack.
     * 
     * @param itemStack the ItemStack to check
     * @return true if the ItemStack is produced by this item provider, false otherwise
     */
    @Deprecated
    default boolean isProducedBy(ItemStack itemStack) {
        return this.canHandle(itemStack);
    }

    /**
     * Checks whether this item provider can handle the given ItemStack.
     * 
     * @param itemStack the ItemStack to check
     * @return true if the item provider can handle the ItemStack, false otherwise
     */
    boolean canHandle(ItemStack itemStack);

    /**
     * Extracts the data (e.g., ID and quantity) from the given ItemStack.
     * 
     * @param itemStack the ItemStack to extract data from
     * @return an Optional containing the extracted data if available, or an empty Optional otherwise
     */
    Optional<D> extractData(ItemStack itemStack);

    /**
     * Creates a new ItemStack based on the provided data.
     * 
     * @param data the data to create the ItemStack from
     * @return an Optional containing the created ItemStack if successful, or an empty Optional otherwise
     */
    Optional<ItemStack> createItemStack(@NonNull D data);

    /**
     * Checks whether the given ItemStack matches the provided data.
     * 
     * @param itemStack the ItemStack to check
     * @param data      the data to match against
     * @return true if the ItemStack matches the data, false otherwise
     */
    boolean matches(ItemStack itemStack, @NonNull D data);

    /**
     * Checks whether an item with the given data exists in the plugin's registry.
     * 
     * @param data the data to check for validity
     * @return true if an item with the given data exists, false otherwise
     */
    boolean isValid(@NonNull D data);
}
