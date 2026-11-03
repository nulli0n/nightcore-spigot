package su.nightexpress.engine0.locale.codec;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.locale.type.LocalizedLabel;
import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;
import su.nightexpress.nightcore.configuration.codec.ConfigCodecs;
import su.nightexpress.nightcore.configuration.exception.CodecReadException;

@NullMarked
public class LocalizedLabelCodec implements ConfigCodec<LocalizedLabel> {

    public static final LocalizedLabelCodec INSTANCE = new LocalizedLabelCodec();

    @Override
    public LocalizedLabel read(FileConfig config, String path) throws CodecReadException {
        String text = config.getOrSet(path, ConfigCodecs.STRING, "Label");

        return new LocalizedLabel(text);
    }

    @Override
    public void write(FileConfig config, String path, LocalizedLabel value) {
        config.set(path, value.label());
    }
}
