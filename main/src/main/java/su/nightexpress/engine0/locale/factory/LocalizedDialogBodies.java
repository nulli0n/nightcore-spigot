package su.nightexpress.engine0.locale.factory;

import java.util.List;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.locale.LocaleDef;
import su.nightexpress.engine0.locale.codec.LocalizedDialogBodyCodec;
import su.nightexpress.engine0.locale.type.LocalizedDialogBody;

@NullMarked
public final class LocalizedDialogBodies {

    private LocalizedDialogBodies() {
    }

    public static LocaleDef<LocalizedDialogBody> body(String... text) {
        return body(List.of(text));
    }

    public static LocaleDef<LocalizedDialogBody> body(List<String> text) {
        LocalizedDialogBody body = new LocalizedDialogBody(String.join("\n", text));

        return new LocaleDef<>(body, LocalizedDialogBodyCodec.INSTANCE);
    }
}
