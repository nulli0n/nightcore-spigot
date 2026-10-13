package su.nightexpress.engine.locale;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.nightcore.configuration.codec.ConfigCodec;

@NullMarked
public record LocaleDef<T>(T defaultValue, ConfigCodec<T> codec) {

}