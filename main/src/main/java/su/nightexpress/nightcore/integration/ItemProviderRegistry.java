package su.nightexpress.nightcore.integration;

import java.util.Optional;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.nightcore.integration.item.ItemProvider;

@NullMarked
public interface ItemProviderRegistry {

    Optional<ItemProvider<?>> findById(String id);
}
