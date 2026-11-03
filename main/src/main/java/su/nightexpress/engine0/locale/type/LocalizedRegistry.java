package su.nightexpress.engine0.locale.type;

import java.util.Map;

import org.bukkit.Keyed;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.nightcore.bridge.BukkitKeys;
import su.nightexpress.nightcore.bridge.key.AdaptedKey;

@NullMarked
public class LocalizedRegistry<E extends Keyed> {

    private final Map<AdaptedKey, String> localizedKeys;

    public LocalizedRegistry(Map<AdaptedKey, String> localizedKeys) {
        this.localizedKeys = localizedKeys;
    }

    public Map<AdaptedKey, String> getLocalizedKeys() {
        return this.localizedKeys;
    }

    public String get(E keyed) {
        AdaptedKey value = BukkitKeys.getKey(keyed);

        return this.localizedKeys.getOrDefault(value, value.asMinimalString());
    }
}
