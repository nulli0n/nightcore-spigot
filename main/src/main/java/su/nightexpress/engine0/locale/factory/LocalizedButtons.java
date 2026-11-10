package su.nightexpress.engine0.locale.factory;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine0.locale.LocaleDef;
import su.nightexpress.engine0.locale.codec.LocalizedButtonCodec;
import su.nightexpress.engine0.locale.type.LocalizedButton;

@NullMarked
public final class LocalizedButtons {

    private LocalizedButtons() {
    }

    public static LocaleDef<LocalizedButton> button(String label) {
        return button(label, null);
    }

    public static LocaleDef<LocalizedButton> button(String label, @Nullable String tooltip) {
        return new LocaleDef<>(new LocalizedButton(label, tooltip), LocalizedButtonCodec.INSTANCE);
    }
}
