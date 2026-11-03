package su.nightexpress.engine0.ui.inventory.action.codec;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.ui.inventory.action.type.SoundAction;
import su.nightexpress.nightcore.bridge.wrap.NightSound;
import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;
import su.nightexpress.nightcore.configuration.codec.ConfigCodecs;
import su.nightexpress.nightcore.configuration.exception.CodecReadException;

@NullMarked
public class SoundActionCodec implements ConfigCodec<SoundAction> {

    public static final SoundActionCodec INSTANCE = new SoundActionCodec();

    @Override
    public SoundAction read(FileConfig config, String path) throws CodecReadException {
        boolean enabled = config.getOrSet(path + ".enabled", ConfigCodecs.BOOLEAN, true);
        NightSound sound = config.get(path + ".sound", ConfigCodecs.NIGHT_SOUND);

        if (sound == null) {
            throw new CodecReadException("Sound not found at path: " + path + ".sound");
        }

        return new SoundAction(enabled, sound);
    }

    @Override
    public void write(FileConfig config, String path, SoundAction value) {
        config.set(path + ".enabled", ConfigCodecs.BOOLEAN, value.enabled());
        config.set(path + ".sound", ConfigCodecs.NIGHT_SOUND, value.sound());
    }
}
