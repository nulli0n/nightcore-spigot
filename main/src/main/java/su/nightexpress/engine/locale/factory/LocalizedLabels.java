package su.nightexpress.engine.locale.factory;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.locale.LocaleDef;
import su.nightexpress.engine.locale.codec.LocalizedLabelCodec;
import su.nightexpress.engine.locale.type.LocalizedLabel;

@NullMarked
public final class LocalizedLabels {

    private LocalizedLabels() {
    }

    public static LocaleDef<LocalizedLabel> label(String text) {
        return new LocaleDef<>(new LocalizedLabel(text), LocalizedLabelCodec.INSTANCE);
    }
}
