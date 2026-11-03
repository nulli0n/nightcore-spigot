package su.nightexpress.nightcore.integration.item;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.nightcore.configuration.codec.ConfigCodec;
import su.nightexpress.nightcore.integration.item.data.ItemIdData;
import su.nightexpress.nightcore.integration.item.data.codec.ItemIdDataCodec;

@NullMarked
public abstract class AbstractIdentifiableProvider implements ItemProvider<ItemIdData> {

    @Override
    public final Class<ItemIdData> getDataType() {
        return ItemIdData.class;
    }

    @Override
    public final ConfigCodec<ItemIdData> getDataCodec() {
        return ItemIdDataCodec.INSTANCE;
    }
}