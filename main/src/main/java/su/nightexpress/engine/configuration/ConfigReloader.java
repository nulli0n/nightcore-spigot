package su.nightexpress.engine.configuration;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.service.PluginAPI;

@NullMarked
public interface ConfigReloader extends PluginAPI {

    void reload();
}