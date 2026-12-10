package su.nightexpress.engine.configuration;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.service.PluginAPI;

@NullMarked
public interface ConfigConsumer extends PluginAPI {

    void consume(ConfigNamespace namespace);
}