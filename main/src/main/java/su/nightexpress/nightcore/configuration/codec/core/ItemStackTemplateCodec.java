package su.nightexpress.nightcore.configuration.codec.core;

import java.util.List;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.bukkit.itemstack.ItemStackDefinition;
import su.nightexpress.engine0.bukkit.itemstack.ItemStackTemplate;
import su.nightexpress.engine0.bukkit.itemstack.composite.CompositeItem;
import su.nightexpress.engine0.bukkit.itemstack.composite.CompositeItemCodec;
import su.nightexpress.nightcore.configuration.codec.DispatchingCodec;
import su.nightexpress.nightcore.configuration.codec.RuleCodecEntry;
import su.nightexpress.nightcore.integration.item.AdaptedItem;
import su.nightexpress.nightcore.integration.item.codec.AdaptedItemCodec;

@NullMarked
public final class ItemStackTemplateCodec {

    private static final String PROVIDER_KEY  = ".provider";
    private static final String MATERIAL_KEY  = ".material";
    private static final String COMPOSITE_KEY = ".base";

    private ItemStackTemplateCodec() {
    }

    public static DispatchingCodec<ItemStackTemplate> create() {
        return new DispatchingCodec<>(List.of(
            new RuleCodecEntry<>(
                AdaptedItem.class,
                (cfg, path) -> cfg.contains(path + PROVIDER_KEY) || cfg.contains(path + ".Provider"),
                AdaptedItemCodec.INSTANCE
            ),
            new RuleCodecEntry<>(
                ItemStackDefinition.class,
                (cfg, path) -> cfg.contains(path + MATERIAL_KEY),
                ItemStackDefinitionCodec.INSTANCE
            ),
            new RuleCodecEntry<>(
                CompositeItem.class,
                (cfg, path) -> cfg.contains(path + COMPOSITE_KEY),
                CompositeItemCodec.INSTANCE
            )
        ));
    }
}
