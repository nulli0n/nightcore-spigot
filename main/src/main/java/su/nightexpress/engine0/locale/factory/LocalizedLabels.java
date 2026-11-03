package su.nightexpress.engine0.locale.factory;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.locale.LocaleDef;
import su.nightexpress.engine0.locale.codec.LocalizedLabelCodec;
import su.nightexpress.engine0.locale.type.LocalizedLabel;

@NullMarked
public final class LocalizedLabels {

    private LocalizedLabels() {
    }

    public static LocaleDef<LocalizedLabel> label(String text) {
        return new LocaleDef<>(new LocalizedLabel(text), LocalizedLabelCodec.INSTANCE);
    }
}
