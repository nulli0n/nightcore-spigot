package su.nightexpress.engine0.locale.factory;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import org.bukkit.Keyed;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.locale.LocaleDef;
import su.nightexpress.engine0.locale.codec.LocalizedRegistryCodec;
import su.nightexpress.engine0.locale.type.LocalizedRegistry;
import su.nightexpress.nightcore.bridge.BukkitKeys;
import su.nightexpress.nightcore.bridge.key.AdaptedKey;
import su.nightexpress.nightcore.util.BukkitThing;
import su.nightexpress.nightcore.util.StringUtil;
import su.nightexpress.nightcore.util.bridge.RegistryType;

@NullMarked
public final class LocalizedRegistries {

    private LocalizedRegistries() {
    }

    public static <E extends Keyed> LocaleDef<LocalizedRegistry<E>> of(RegistryType<E> registry) {
        return of(registry, value -> StringUtil.capitalizeUnderscored(BukkitThing.getValue(value)));
    }

    public static <E extends Keyed> LocaleDef<LocalizedRegistry<E>> of(RegistryType<E> registry,
                                                                       Function<E, String> defaultTranslator) {
        Map<AdaptedKey, String> localizedKeys = new HashMap<>();
        LocalizedRegistryCodec<E> codec = LocalizedRegistryCodec.of(registry);

        BukkitThing.getAll(registry).forEach(value -> {
            String translated = defaultTranslator.apply(value);
            localizedKeys.put(BukkitKeys.getKey(value), translated);
        });

        return new LocaleDef<>(new LocalizedRegistry<>(localizedKeys), codec);
    }
}
