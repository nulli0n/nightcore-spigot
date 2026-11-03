package su.nightexpress.nightcore.integration.item.bukkit;

import java.util.Optional;

import org.bukkit.inventory.ItemStack;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.nightcore.configuration.codec.ConfigCodec;
import su.nightexpress.nightcore.integration.item.ItemProvider;
import su.nightexpress.nightcore.integration.item.ItemProviderKeys;
import su.nightexpress.nightcore.integration.item.data.ItemSnbtData;
import su.nightexpress.nightcore.integration.item.data.codec.ItemSnbtDataCodec;
import su.nightexpress.nightcore.util.ItemTag;

@NullMarked
public class BukkitItemProvider implements ItemProvider<ItemSnbtData> {

    public static final BukkitItemProvider INSTANCE = new BukkitItemProvider();

    @Override
    public String getId() {
        return ItemProviderKeys.BUKKIT;
    }

    @Override
    public boolean isAvailable() {
        return true;
    }

    @Override
    public boolean isProducedBy(ItemStack itemStack) {
        return true;
    }

    @Override
    public Optional<ItemStack> createItemStack(ItemSnbtData data) {
        return data.tag().createOptional();
    }

    @Override
    public Optional<ItemSnbtData> extractData(ItemStack itemStack) {
        ItemTag tag = ItemTag.of(itemStack);
        int amount = itemStack.getAmount();

        return Optional.of(new ItemSnbtData(tag, amount));
    }

    @Override
    public ConfigCodec<ItemSnbtData> getDataCodec() {
        return ItemSnbtDataCodec.INSTANCE;
    }

    @Override
    public Class<ItemSnbtData> getDataType() {
        return ItemSnbtData.class;
    }

    @Override
    public boolean isValid(ItemSnbtData data) {
        return this.createItemStack(data).isPresent();
    }

    @Override
    public boolean matches(ItemStack itemStack, ItemSnbtData data) {
        return this.createItemStack(data).map(itemStack::isSimilar).orElse(false);
    }
}
