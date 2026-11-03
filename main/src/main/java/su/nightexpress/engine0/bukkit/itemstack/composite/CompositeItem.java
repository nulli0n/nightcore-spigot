package su.nightexpress.engine0.bukkit.itemstack.composite;

import java.util.function.Consumer;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine0.bukkit.itemstack.ItemStackDefinition;
import su.nightexpress.engine0.bukkit.itemstack.ItemStackTemplate;
import su.nightexpress.engine0.bukkit.itemstack.meta.TinyItemMeta;
import su.nightexpress.nightcore.integration.item.AdaptedItem;

@NullMarked
public class CompositeItem implements ItemStackTemplate {

    private final ItemStackTemplate      baseItem;
    private final @Nullable TinyItemMeta metaOverrides;

    public CompositeItem(ItemStackTemplate baseItem, @Nullable TinyItemMeta metaOverrides) {
        this.baseItem = baseItem;
        this.metaOverrides = metaOverrides;
    }

    public ItemStackTemplate getBaseItem() {
        return this.baseItem;
    }

    public @Nullable TinyItemMeta getMetaOverrides() {
        return this.metaOverrides;
    }

    @Override
    public @Nullable ItemStack createItem() {
        ItemStack baseStack = this.baseItem.createItem();
        if (baseStack == null) {
            return null;
        }

        if (this.metaOverrides != null) {
            this.metaOverrides.applyTo(baseStack);
        }

        return baseStack;
    }

    public static Builder definition(Material material) {
        return new Builder(ItemStackDefinition.of(material));
    }

    public static Builder definition(Material material, int amount) {
        return new Builder(ItemStackDefinition.of(material, amount));
    }

    public static Builder definition(ItemStack stack) {
        return new Builder(ItemStackDefinition.of(stack));
    }

    public static Builder adapted(AdaptedItem adaptedItem) {
        return new Builder(adaptedItem);
    }

    public static class Builder {

        private final ItemStackTemplate baseItem;

        private @Nullable TinyItemMeta meta;

        public Builder(ItemStackTemplate baseItem) {
            this.baseItem = baseItem;
        }

        public Builder meta(@Nullable TinyItemMeta meta) {
            this.meta = meta;
            return this;
        }

        public Builder meta(Consumer<TinyItemMeta.Builder> consumer) {
            TinyItemMeta.Builder builder = new TinyItemMeta.Builder();
            consumer.accept(builder);

            return this.meta(builder.build());
        }

        public CompositeItem build() {
            return new CompositeItem(this.baseItem, this.meta);
        }
    }
}
