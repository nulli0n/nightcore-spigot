package su.nightexpress.engine.locale;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.service.PluginAPI;

@NullMarked
public interface LocaleReloader extends PluginAPI {

    void reload();
}
