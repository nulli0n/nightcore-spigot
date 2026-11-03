package su.nightexpress.engine0.ui.inventory.slot.codec;

import java.util.TreeMap;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.ui.inventory.slot.SlotPattern;
import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;
import su.nightexpress.nightcore.configuration.codec.ConfigCodecs;
import su.nightexpress.nightcore.configuration.exception.CodecReadException;

@NullMarked
public class SlotPatternCodec implements ConfigCodec<SlotPattern> {

    public static final SlotPatternCodec INSTANCE = new SlotPatternCodec();

    private static final ConfigCodec<TreeMap<Integer, int[]>> MAP_TYPE = ConfigCodecs.forIntTreeMap(
        ConfigCodecs.INT_ARRAY
    );

    @Override
    public SlotPattern read(FileConfig config, String path) throws CodecReadException {
        TreeMap<Integer, int[]> layouts = MAP_TYPE.read(config, path);

        return new SlotPattern(layouts);
    }

    @Override
    public void write(FileConfig config, String path, SlotPattern value) {
        MAP_TYPE.write(config, path, new TreeMap<>(value.getLayouts()));
    }
}
