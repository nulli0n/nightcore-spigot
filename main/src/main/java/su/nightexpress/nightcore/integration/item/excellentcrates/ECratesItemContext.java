package su.nightexpress.nightcore.integration.item.excellentcrates;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.id.Identifier;
import su.nightexpress.nightcore.integration.item.data.ItemData;

@NullMarked
public record ECratesItemContext(ECratesItemType type,
                                 Identifier itemId,
                                 int amount) implements ItemData {

}
