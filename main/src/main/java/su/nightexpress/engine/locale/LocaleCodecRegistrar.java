package su.nightexpress.engine.locale;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.locale.codec.LocalizedButtonCodec;
import su.nightexpress.engine.locale.codec.LocalizedDialogBodyCodec;
import su.nightexpress.engine.locale.codec.LocalizedLabelCodec;
import su.nightexpress.engine.locale.codec.LocalizedMenuItemCodec;
import su.nightexpress.engine.locale.codec.LocalizedMessageCodec;
import su.nightexpress.engine.locale.type.LocalizedButton;
import su.nightexpress.engine.locale.type.LocalizedDialogBody;
import su.nightexpress.engine.locale.type.LocalizedLabel;
import su.nightexpress.engine.locale.type.LocalizedMenuItem;
import su.nightexpress.engine.locale.type.LocalizedMessage;
import su.nightexpress.nightcore.configuration.codec.ConfigCodecs;

@NullMarked
public final class LocaleCodecRegistrar {

    private LocaleCodecRegistrar() {
    }

    public static void register() {
        ConfigCodecs.register(LocalizedMessage.class, LocalizedMessageCodec.INSTANCE);
        ConfigCodecs.register(LocalizedLabel.class, LocalizedLabelCodec.INSTANCE);
        ConfigCodecs.register(LocalizedMenuItem.class, LocalizedMenuItemCodec.INSTANCE);
        ConfigCodecs.register(LocalizedButton.class, LocalizedButtonCodec.INSTANCE);
        ConfigCodecs.register(LocalizedDialogBody.class, LocalizedDialogBodyCodec.INSTANCE);
    }
}
