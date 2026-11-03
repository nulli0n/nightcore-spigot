package su.nightexpress.engine0.bukkit.itemstack.meta;

import java.util.List;

import org.bukkit.Color;
import org.bukkit.NamespacedKey;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.bukkit.codec.BukkitColorCodec;
import su.nightexpress.nightcore.bridge.BukkitKeys;
import su.nightexpress.nightcore.bridge.key.AdaptedKey;
import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;
import su.nightexpress.nightcore.configuration.codec.ConfigCodecs;
import su.nightexpress.nightcore.configuration.exception.CodecReadException;
import su.nightexpress.nightcore.util.Lists;
import su.nightexpress.nightcore.util.Numbers;

@NullMarked
public class TinyItemMetaCodec implements ConfigCodec<TinyItemMeta> {

    public static final TinyItemMetaCodec INSTANCE = new TinyItemMetaCodec();

    @Override
    public TinyItemMeta read(FileConfig config, String path) throws CodecReadException {
        String name = config.get(path + ".item_name", ConfigCodecs.STRING);
        List<String> lore = config.get(path + ".lore", ConfigCodecs.STRING_LIST);

        String skinUrl = config.get(path + ".skin_url", ConfigCodecs.STRING);
        Color color = config.get(path + ".color", BukkitColorCodec.INSTANCE);

        List<Float> modelFloats = config.get(path + ".custom_model_data.floats",
            ConfigCodecs.forList(s -> Numbers.parseFloat(s).orElse(null))
        );

        List<String> modelStrings = config.get(path + ".custom_model_data.strings", ConfigCodecs.STRING_LIST);
        List<Boolean> modelBooleans = config.get(path + ".custom_model_data.booleans", ConfigCodecs.forList(
            Boolean::parseBoolean));
        List<Color> modelColors = config.get(path + ".custom_model_data.colors",
            ConfigCodecs.forList(BukkitColorCodec::deserialize)
        );

        AdaptedKey itemModel = config.getOptional(path + ".item_model", ConfigCodecs.STRING)
            .flatMap(s -> BukkitKeys.parse(s))
            .orElse(null);

        Boolean enchantGlint = config.get(path + ".enchant_glint", ConfigCodecs.BOOLEAN);

        AdaptedKey tooltipStyle = config.getOptional(path + ".tooltip.style", ConfigCodecs.STRING)
            .flatMap(s -> BukkitKeys.parse(s))
            .orElse(null);

        Boolean hideComponents = config.get(path + ".tooltip.hide_components", ConfigCodecs.BOOLEAN);
        Boolean hideTooltip = config.get(path + ".tooltip.hide_tooltip", ConfigCodecs.BOOLEAN);


        return TinyItemMeta.builder()
            .setName(name)
            .setLore(lore)
            .setSkinUrl(skinUrl)
            .setColor(color)
            .setModelFloats(modelFloats)
            .setModelStrings(modelStrings)
            .setModelBooleans(modelBooleans)
            .setModelColors(modelColors)
            .setItemModel(itemModel == null ? null : itemModel.bukkit())
            .setTooltipStyle(tooltipStyle == null ? null : tooltipStyle.bukkit())
            .setEnchantGlint(enchantGlint)
            .setHideComponents(hideComponents)
            .setHideTooltip(hideTooltip)
            .build();
    }

    @Override
    public void write(FileConfig config, String path, TinyItemMeta value) {
        config.set(path + ".item_name", ConfigCodecs.STRING, value.getName());
        config.set(path + ".lore", ConfigCodecs.STRING_LIST, value.getLore());
        config.set(path + ".skin_url", ConfigCodecs.STRING, value.getSkinUrl());
        config.set(path + ".color", BukkitColorCodec.INSTANCE, value.getColor());

        List<Float> modelFloats = value.getModelFloats();
        List<String> modelStrings = value.getModelStrings();
        List<Boolean> modelBooleans = value.getModelBooleans();
        List<Color> modelColors = value.getModelColors();

        NamespacedKey itemModel = value.getItemModel();
        NamespacedKey tooltipStyle = value.getTooltipStyle();

        config.set(path + ".custom_model_data.floats", ConfigCodecs.STRING_LIST,
            modelFloats == null ? null : Lists.modify(modelFloats, f -> f.toString()));

        config.set(path + ".custom_model_data.strings", ConfigCodecs.STRING_LIST, modelStrings);

        config.set(path + ".custom_model_data.booleans", ConfigCodecs.STRING_LIST,
            modelBooleans == null ? null : Lists.modify(modelBooleans, b -> b.toString()));

        config.set(path + ".custom_model_data.colors", ConfigCodecs.STRING_LIST,
            modelColors == null ? null : Lists.modify(modelColors, c -> BukkitColorCodec.serialize(c)));

        config.set(path + ".item_model", ConfigCodecs.STRING, itemModel == null ? null : itemModel.toString());

        config.set(path + ".enchant_glint", ConfigCodecs.BOOLEAN, value.getEnchantGlint());
        config.set(path + ".tooltip.style", ConfigCodecs.STRING, tooltipStyle == null ? null : tooltipStyle.toString());
        config.set(path + ".tooltip.hide_components", ConfigCodecs.BOOLEAN, value.getHideComponents());
        config.set(path + ".tooltip.hide_tooltip", ConfigCodecs.BOOLEAN, value.getHideTooltip());
    }
}
