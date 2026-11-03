package su.nightexpress.engine0.bukkit.itemstack.meta;

import java.util.List;
import java.util.Set;

import org.bukkit.Color;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import io.papermc.paper.datacomponent.DataComponentType;
import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.CustomModelData;
import io.papermc.paper.datacomponent.item.TooltipDisplay;
import su.nightexpress.engine0.locale.LocaleKey;
import su.nightexpress.engine0.locale.type.LocalizedMenuItem;
import su.nightexpress.nightcore.util.BukkitThing;
import su.nightexpress.nightcore.util.ItemUtil;
import su.nightexpress.nightcore.util.bridge.RegistryType;
import su.nightexpress.nightcore.util.profile.PlayerProfiles;

@NullMarked
public final class TinyItemMeta {

    private final @Nullable String       name;
    private final @Nullable List<String> lore;

    private final @Nullable String skinUrl;
    private final @Nullable Color  color;

    private final @Nullable List<Float>   modelFloats;
    private final @Nullable List<String>  modelStrings;
    private final @Nullable List<Boolean> modelBooleans;
    private final @Nullable List<Color>   modelColors;

    private final @Nullable NamespacedKey itemModel;
    private final @Nullable NamespacedKey tooltipStyle;

    private final @Nullable Boolean enchantGlint;
    private final @Nullable Boolean hideComponents;
    private final @Nullable Boolean hideTooltip;

    private TinyItemMeta(Builder builder) {
        this.name = builder.name;
        this.lore = builder.lore;
        this.skinUrl = builder.skinUrl;
        this.color = builder.color;
        this.modelFloats = builder.modelFloats;
        this.modelStrings = builder.modelStrings;
        this.modelBooleans = builder.modelBooleans;
        this.modelColors = builder.modelColors;
        this.itemModel = builder.itemModel;
        this.tooltipStyle = builder.tooltipStyle;
        this.enchantGlint = builder.enchantGlint;
        this.hideComponents = builder.hideComponents;
        this.hideTooltip = builder.hideTooltip;
    }

    public static Builder builder() {
        return new Builder();
    }

    public void applyTo(ItemStack itemStack) {
        ItemUtil.editMeta(itemStack, meta -> this.applyMeta(meta));

        this.applyCustomModelData(itemStack);
        this.applyHideComponents(itemStack);
    }

    private void applyMeta(ItemMeta meta) {
        if (this.skinUrl != null && meta instanceof SkullMeta skullMeta) {
            PlayerProfiles.createStaticTexturedProfile(skinUrl).apply(skullMeta);
        }

        if (this.enchantGlint != null && this.enchantGlint) {
            meta.setEnchantmentGlintOverride(true);
        }

        if (this.itemModel != null) {
            meta.setItemModel(this.itemModel);
        }

        if (this.tooltipStyle != null) {
            meta.setTooltipStyle(this.tooltipStyle);
        }

        this.applyNameLore(meta);
        this.applyColor(meta);
    }

    private void applyNameLore(ItemMeta meta) {
        String name = this.name;
        List<String> lore = this.lore;

        if (name != null) {
            ItemUtil.setItemName(meta, name);
        }
        if (lore != null) {
            ItemUtil.setLore(meta, lore);
        }
    }

    private void applyColor(ItemMeta meta) {
        if (this.color == null) return;

        switch (meta) {
            case LeatherArmorMeta armorMeta -> armorMeta.setColor(this.color);
            case PotionMeta potionMeta -> potionMeta.setColor(this.color);
            default -> {
            }
        }
    }

    private void applyCustomModelData(ItemStack itemStack) {
        CustomModelData.Builder customModelData = CustomModelData.customModelData();
        if (this.modelBooleans != null) {
            customModelData.addFlags(this.modelBooleans);
        }
        if (this.modelFloats != null) {
            customModelData.addFloats(this.modelFloats);
        }
        if (this.modelStrings != null) {
            customModelData.addStrings(this.modelStrings);
        }
        if (this.modelColors != null) {
            customModelData.addColors(this.modelColors);
        }
        itemStack.setData(DataComponentTypes.CUSTOM_MODEL_DATA, customModelData);
    }

    private void applyHideComponents(ItemStack itemStack) {
        TooltipDisplay.Builder tooltipDisplay = TooltipDisplay.tooltipDisplay();

        if (this.hideTooltip != null && this.hideTooltip) {
            tooltipDisplay.hideTooltip(true);
        }

        if (this.hideComponents == null || !this.hideComponents) {
            Set<DataComponentType> components = BukkitThing.getAll(RegistryType.Paper.DATA_COMPONENT_TYPE);

            components.remove(DataComponentTypes.LORE);
            components.remove(DataComponentTypes.ITEM_NAME);
            components.remove(DataComponentTypes.ITEM_MODEL);
            components.remove(DataComponentTypes.CUSTOM_NAME);
            components.remove(DataComponentTypes.CUSTOM_MODEL_DATA);
            components.remove(DataComponentTypes.TOOLTIP_DISPLAY);
            components.remove(DataComponentTypes.TOOLTIP_STYLE);

            tooltipDisplay.hiddenComponents(components);
        }

        itemStack.setData(DataComponentTypes.TOOLTIP_DISPLAY, tooltipDisplay);
    }

    public @Nullable String getName() {
        return name;
    }

    public @Nullable List<String> getLore() {
        return lore;
    }

    public @Nullable String getSkinUrl() {
        return skinUrl;
    }

    public @Nullable Color getColor() {
        return color;
    }

    public @Nullable List<Float> getModelFloats() {
        return modelFloats;
    }

    public @Nullable List<String> getModelStrings() {
        return modelStrings;
    }

    public @Nullable List<Boolean> getModelBooleans() {
        return modelBooleans;
    }

    public @Nullable List<Color> getModelColors() {
        return modelColors;
    }

    public @Nullable NamespacedKey getItemModel() {
        return itemModel;
    }

    public @Nullable NamespacedKey getTooltipStyle() {
        return tooltipStyle;
    }

    public @Nullable Boolean getEnchantGlint() {
        return enchantGlint;
    }

    public @Nullable Boolean getHideComponents() {
        return hideComponents;
    }

    public @Nullable Boolean getHideTooltip() {
        return hideTooltip;
    }

    public static class Builder {

        private @Nullable String       name;
        private @Nullable List<String> lore;

        private @Nullable String skinUrl;
        private @Nullable Color  color;

        private @Nullable List<Float>   modelFloats;
        private @Nullable List<String>  modelStrings;
        private @Nullable List<Boolean> modelBooleans;
        private @Nullable List<Color>   modelColors;

        private @Nullable NamespacedKey itemModel;
        private @Nullable NamespacedKey tooltipStyle;

        private @Nullable Boolean enchantGlint;
        private @Nullable Boolean hideComponents;
        private @Nullable Boolean hideTooltip;

        public Builder setName(@Nullable String name) {
            this.name = name;
            return this;
        }

        public Builder setLore(@Nullable List<String> lore) {
            this.lore = lore == null ? lore : List.copyOf(lore);
            return this;
        }

        public Builder setNameLore(LocaleKey<LocalizedMenuItem> key) {
            return setNameLore(key.get());
        }

        public Builder setNameLore(LocalizedMenuItem item) {
            this.name = item.name();
            this.lore = item.lore() == null ? item.lore() : List.copyOf(item.lore());
            return this;
        }

        public Builder setSkinUrl(@Nullable String skinUrl) {
            this.skinUrl = skinUrl;
            return this;
        }

        public Builder setColor(@Nullable Color color) {
            this.color = color;
            return this;
        }

        public Builder setModelFloats(@Nullable List<Float> modelFloats) {
            this.modelFloats = modelFloats == null ? modelFloats : List.copyOf(modelFloats);
            return this;
        }

        public Builder setModelStrings(@Nullable List<String> modelStrings) {
            this.modelStrings = modelStrings == null ? modelStrings : List.copyOf(modelStrings);
            return this;
        }

        public Builder setModelBooleans(@Nullable List<Boolean> modelBooleans) {
            this.modelBooleans = modelBooleans == null ? modelBooleans : List.copyOf(modelBooleans);
            return this;
        }

        public Builder setModelColors(@Nullable List<Color> modelColors) {
            this.modelColors = modelColors == null ? modelColors : List.copyOf(modelColors);
            return this;
        }

        public Builder setItemModel(@Nullable NamespacedKey itemModel) {
            this.itemModel = itemModel;
            return this;
        }

        public Builder setTooltipStyle(@Nullable NamespacedKey tooltipStyle) {
            this.tooltipStyle = tooltipStyle;
            return this;
        }

        public Builder setEnchantGlint(@Nullable Boolean enchantGlint) {
            this.enchantGlint = enchantGlint;
            return this;
        }

        public Builder setHideComponents(@Nullable Boolean hideComponents) {
            this.hideComponents = hideComponents;
            return this;
        }

        public Builder setHideTooltip(@Nullable Boolean hideTooltip) {
            this.hideTooltip = hideTooltip;
            return this;
        }

        public TinyItemMeta build() {
            return new TinyItemMeta(this);
        }
    }
}
