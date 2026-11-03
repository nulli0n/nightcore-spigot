package su.nightexpress.engine0.locale.factory;

import java.util.function.Consumer;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.locale.LocaleDef;
import su.nightexpress.engine0.locale.codec.LocalizedMenuItemCodec;
import su.nightexpress.engine0.locale.type.LocalizedMenuItem;

@NullMarked
public final class LocalizedMenuItems {

    private LocalizedMenuItems() {
    }

    public static LocaleDef<LocalizedMenuItem> item(String name, Consumer<LocalizedMenuItem.Builder> consumer) {
        LocalizedMenuItem.Builder builder = LocalizedMenuItem.builder(name);
        consumer.accept(builder);

        return new LocaleDef<>(builder.build(), LocalizedMenuItemCodec.INSTANCE);
    }

    public static LocaleDef<LocalizedMenuItem> item(String name) {
        return item(name, builder -> {
            // Nothing
        });
    }
}
