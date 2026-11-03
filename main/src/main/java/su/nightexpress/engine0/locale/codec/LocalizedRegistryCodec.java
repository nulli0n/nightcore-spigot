package su.nightexpress.engine0.locale.codec;

import java.util.HashMap;
import java.util.Map;

import org.bukkit.Keyed;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.locale.type.LocalizedRegistry;
import su.nightexpress.nightcore.bridge.BukkitKeys;
import su.nightexpress.nightcore.bridge.key.AdaptedKey;
import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;
import su.nightexpress.nightcore.configuration.codec.ConfigCodecs;
import su.nightexpress.nightcore.configuration.exception.CodecReadException;
import su.nightexpress.nightcore.util.BukkitThing;
import su.nightexpress.nightcore.util.StringUtil;
import su.nightexpress.nightcore.util.bridge.RegistryType;

@NullMarked
public class LocalizedRegistryCodec<E extends Keyed> implements ConfigCodec<LocalizedRegistry<E>> {

    private final RegistryType<E> registry;

    public LocalizedRegistryCodec(RegistryType<E> registry) {
        this.registry = registry;
    }

    public static <E extends Keyed> LocalizedRegistryCodec<E> of(RegistryType<E> registry) {
        return new LocalizedRegistryCodec<>(registry);
    }

    @Override
    public LocalizedRegistry<E> read(FileConfig config, String path) throws CodecReadException {
        Map<AdaptedKey, String> localeMap = new HashMap<>();

        BukkitThing.getAll(registry).forEach(keyed -> {
            AdaptedKey key = BukkitKeys.getKey(keyed);

            String text = config.getOrSet(path + "." + key, ConfigCodecs.STRING,
                StringUtil.capitalizeUnderscored(key.asMinimalString())
            );

            localeMap.put(key, text);
        });

        return new LocalizedRegistry<>(localeMap);
    }

    @Override
    public void write(FileConfig config, String path, LocalizedRegistry<E> value) {
        value.getLocalizedKeys().forEach((key, text) -> {
            config.set(path + "." + key, ConfigCodecs.STRING, text);
        });
    }
}
