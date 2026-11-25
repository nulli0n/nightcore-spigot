package su.nightexpress.nightcore.integration.item.bukkit;

import java.util.Optional;

import org.bukkit.inventory.ItemStack;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.bukkit.itemstack.ItemStackDefinition;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;
import su.nightexpress.nightcore.configuration.codec.core.ItemStackDefinitionCodec;
import su.nightexpress.nightcore.integration.item.ItemProvider;
import su.nightexpress.nightcore.integration.item.ItemProviderKeys;

@NullMarked
public class VanillaItemDefinitionProvider implements ItemProvider<ItemStackDefinition> {

    public static final VanillaItemDefinitionProvider INSTANCE = new VanillaItemDefinitionProvider();

    @Override
    public boolean canHandle(ItemStack itemStack) {
        return !itemStack.hasItemMeta();
    }

    @Override
    public Optional<ItemStack> createItemStack(ItemStackDefinition data) {
        return data.createOptional();
    }

    @Override
    public Optional<ItemStackDefinition> extractData(ItemStack itemStack) {
        return Optional.of(ItemStackDefinition.of(itemStack));
    }

    @Override
    public ConfigCodec<ItemStackDefinition> getDataCodec() {
        return ItemStackDefinitionCodec.INSTANCE;
    }

    @Override
    public Class<ItemStackDefinition> getDataType() {
        return ItemStackDefinition.class;
    }

    @Override
    public String getId() {
        return ItemProviderKeys.VANILLA_DEFINITION;
    }

    @Override
    public boolean isAvailable() {
        return true;
    }

    @Override
    public boolean isValid(ItemStackDefinition data) {
        return true;
    }

    @Override
    public boolean matches(ItemStack itemStack, ItemStackDefinition data) {
        return itemStack.getType() == data.getMaterial() && !itemStack.hasItemMeta();
    }
}
