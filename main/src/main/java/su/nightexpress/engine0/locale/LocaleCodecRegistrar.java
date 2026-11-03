package su.nightexpress.engine0.locale;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.locale.codec.LocalizedButtonCodec;
import su.nightexpress.engine0.locale.codec.LocalizedDialogBodyCodec;
import su.nightexpress.engine0.locale.codec.LocalizedLabelCodec;
import su.nightexpress.engine0.locale.codec.LocalizedMenuItemCodec;
import su.nightexpress.engine0.locale.codec.LocalizedMessageCodec;
import su.nightexpress.engine0.locale.type.LocalizedButton;
import su.nightexpress.engine0.locale.type.LocalizedDialogBody;
import su.nightexpress.engine0.locale.type.LocalizedLabel;
import su.nightexpress.engine0.locale.type.LocalizedMenuItem;
import su.nightexpress.engine0.locale.type.LocalizedMessage;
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
