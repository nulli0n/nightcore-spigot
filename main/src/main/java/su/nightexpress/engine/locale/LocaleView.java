package su.nightexpress.engine.locale;

import java.util.function.Supplier;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.service.PluginAPI;

@NullMarked
public interface LocaleView extends PluginAPI {

    <T> T get(LocaleKey<T> key);

    /** Returns a Supplier<T> that always reads the current value. */
    default <T> Supplier<T> bind(LocaleKey<T> key) {
        return () -> this.get(key);
    }
}