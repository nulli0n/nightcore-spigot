package su.nightexpress.engine0.service;

import org.jspecify.annotations.NullMarked;

@NullMarked
public record ServiceKey<T extends PluginAPI>(Class<T> type, String name) {

}
