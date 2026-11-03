package su.nightexpress.engine0.locale.codec;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.locale.type.LocalizedButton;
import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;
import su.nightexpress.nightcore.configuration.codec.ConfigCodecs;
import su.nightexpress.nightcore.configuration.exception.CodecReadException;

@NullMarked
public class LocalizedButtonCodec implements ConfigCodec<LocalizedButton> {

    public static final LocalizedButtonCodec INSTANCE = new LocalizedButtonCodec();

    @Override
    public LocalizedButton read(FileConfig config, String path) throws CodecReadException {
        String label = config.getOrSet(path + ".label", ConfigCodecs.STRING, "Button");
        String tooltip = config.get(path + ".tooltip", ConfigCodecs.STRING);

        return new LocalizedButton(label, tooltip);
    }

    @Override
    public void write(FileConfig config, String path, LocalizedButton value) {
        config.set(path + ".label", value.label());
        config.set(path + ".tooltip", value.tooltip());
    }
}
