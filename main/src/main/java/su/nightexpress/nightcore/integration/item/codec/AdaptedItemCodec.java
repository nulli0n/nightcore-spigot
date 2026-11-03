package su.nightexpress.nightcore.integration.item.codec;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;
import su.nightexpress.nightcore.configuration.codec.ConfigCodecs;
import su.nightexpress.nightcore.configuration.exception.CodecReadException;
import su.nightexpress.nightcore.integration.item.AdaptedItem;
import su.nightexpress.nightcore.integration.item.ItemBridge;
import su.nightexpress.nightcore.integration.item.ItemProvider;
import su.nightexpress.nightcore.integration.item.ItemProviderKeys;
import su.nightexpress.nightcore.integration.item.data.ItemData;

@NullMarked
public final class AdaptedItemCodec implements ConfigCodec<AdaptedItem> {

    public static final AdaptedItemCodec INSTANCE = new AdaptedItemCodec();

    private static final String PROVIDER_KEY        = ".provider";
    private static final String LEGACY_PROVIDER_KEY = ".Provider";

    private AdaptedItemCodec() {
    }

    @Override
    public AdaptedItem read(FileConfig config, String path) throws CodecReadException {
        if (config.contains(path + LEGACY_PROVIDER_KEY)) {
            String oldProviderId = config.get(path + LEGACY_PROVIDER_KEY, ConfigCodecs.STRING);
            config.set(path + PROVIDER_KEY, oldProviderId);
            config.remove(path + LEGACY_PROVIDER_KEY);
        }

        String providerId = config.getString(path + PROVIDER_KEY, ItemProviderKeys.BUKKIT);

        ItemProvider<?> provider = ItemBridge.get().findById(providerId)
            .orElseThrow(() -> new CodecReadException("Unknown provider '" + providerId + "' at path: " + path));

        return this.readWithProvider(config, path, provider);
    }

    private <D extends ItemData> AdaptedItem readWithProvider(FileConfig config,
                                                              String path,
                                                              ItemProvider<D> provider) throws CodecReadException {
        D data = provider.getDataCodec().read(config, path);
        return AdaptedItem.of(provider, data);
    }

    @Override
    public void write(FileConfig config, String path, AdaptedItem item) {
        config.set(path + PROVIDER_KEY, item.getProviderId());
        this.writeCaptured(config, path, item.getTypedEntry());
    }

    private <D extends ItemData> void writeCaptured(FileConfig config,
                                                    String path,
                                                    AdaptedItem.TypedEntry<D> entry) {
        entry.provider().getDataCodec().write(config, path, entry.data());
    }
}