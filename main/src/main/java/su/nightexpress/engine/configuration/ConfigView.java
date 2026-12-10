package su.nightexpress.engine.configuration;

import java.util.function.Supplier;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.service.PluginAPI;

@NullMarked
public interface ConfigView extends PluginAPI {

    <T> T get(ConfigKey<T> key);

    /** Returns a Supplier<T> that always reads the current value. */
    default <T> Supplier<T> bind(ConfigKey<T> key) {
        return () -> this.get(key);
    }
}