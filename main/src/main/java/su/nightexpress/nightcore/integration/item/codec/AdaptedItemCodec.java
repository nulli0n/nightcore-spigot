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
import su.nightexpress.nightcore.integration.item.ParametizedAdaptedItem;
import su.nightexpress.nightcore.integration.item.data.ItemData;

@NullMarked
public final class AdaptedItemCodec implements ConfigCodec<AdaptedItem> {

    public static final AdaptedItemCodec INSTANCE = new AdaptedItemCodec();

    private static final String PROVIDER_KEY = ".provider";

    @Override
    public AdaptedItem read(FileConfig config, String path) throws CodecReadException {
        if (config.contains(path + ".Provider")) {
            String oldProviderId = config.get(path + ".Provider", ConfigCodecs.STRING);
            config.set(path + PROVIDER_KEY, oldProviderId);
            config.remove(path + ".Provider");
        }

        String providerId = config.getString(path + PROVIDER_KEY, ItemProviderKeys.BUKKIT);

        ItemProvider<?> provider = ItemBridge.get().findById(providerId)
            .orElseThrow(() -> new CodecReadException("Unknown provider '" + providerId + "' at path: " + path));

        return readWithProvider(config, path, provider);
    }

    private <D extends ItemData> AdaptedItem readWithProvider(FileConfig config,
                                                              String path,
                                                              ItemProvider<D> provider) throws CodecReadException {
        D data = provider.getDataCodec().read(config, path);
        return new ParametizedAdaptedItem<>(provider, data);
    }

    @Override
    public void write(FileConfig config, String path, AdaptedItem item) {
        if (item instanceof ParametizedAdaptedItem<?> typedItem) {
            config.set(path + PROVIDER_KEY, typedItem.getProviderId());
            this.writeCaptured(config, path, typedItem);
        }
    }

    private <D extends ItemData> void writeCaptured(FileConfig config,
                                                    String path,
                                                    ParametizedAdaptedItem<D> item) {
        ItemProvider<D> provider = item.getProvider();
        D data = item.getData();
        provider.getDataCodec().write(config, path, data);
    }
}
