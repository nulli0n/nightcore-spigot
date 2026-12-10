package su.nightexpress.nightcore.integration.item.excellentcrates.codec;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.id.Identifier;
import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;
import su.nightexpress.nightcore.configuration.codec.ConfigCodecs;
import su.nightexpress.nightcore.configuration.exception.CodecReadException;
import su.nightexpress.nightcore.integration.item.excellentcrates.ECratesItemContext;
import su.nightexpress.nightcore.integration.item.excellentcrates.ECratesItemType;

@NullMarked
public class ECratesItemContextCodec implements ConfigCodec<ECratesItemContext> {

    public static final ECratesItemContextCodec INSTANCE = new ECratesItemContextCodec();

    @Override
    public ECratesItemContext read(FileConfig config, String path) throws CodecReadException {
        Identifier itemId = config.getOrSet(path + ".item_id", Identifier.class, new Identifier("null"));
        ECratesItemType type = config.getOrSet(path + ".type",
            ConfigCodecs.forEnum(ECratesItemType.class),
            ECratesItemType.CRATE
        );
        int amount = config.getOrSet(path + ".amount", ConfigCodecs.INT, 1);

        ECratesItemContext context = new ECratesItemContext(type, itemId, amount);

        return context;
    }

    @Override
    public void write(FileConfig config, String path, ECratesItemContext value) {
        config.set(path + ".item_id", value.itemId());
        config.set(path + ".type", ConfigCodecs.forEnum(ECratesItemType.class), value.type());
        config.set(path + ".amount", value.amount());
    }
}
