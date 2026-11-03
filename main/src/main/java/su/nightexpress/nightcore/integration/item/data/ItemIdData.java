package su.nightexpress.nightcore.integration.item.data;

import org.jspecify.annotations.NullMarked;

@NullMarked
public record ItemIdData(String itemId, int amount) implements ItemData {
}
