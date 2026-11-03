package su.nightexpress.nightcore.integration.item.data;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.nightcore.util.ItemTag;

@NullMarked
public record ItemSnbtData(ItemTag tag, int amount) implements ItemData {
}