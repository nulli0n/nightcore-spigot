package su.nightexpress.engine.locale;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.service.PluginAPI;

@NullMarked
public interface LocaleConsumer extends PluginAPI {

    void consume(LocaleNamespace namespace);
}
