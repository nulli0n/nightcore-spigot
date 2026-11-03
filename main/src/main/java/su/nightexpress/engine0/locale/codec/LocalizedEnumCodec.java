package su.nightexpress.engine0.locale.codec;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.locale.type.LocalizedEnum;
import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;
import su.nightexpress.nightcore.configuration.codec.ConfigCodecs;
import su.nightexpress.nightcore.configuration.exception.CodecReadException;
import su.nightexpress.nightcore.util.StringUtil;

@NullMarked
public class LocalizedEnumCodec<E extends Enum<E>> implements ConfigCodec<LocalizedEnum<E>> {

    private final Class<E> type;

    public LocalizedEnumCodec(Class<E> type) {
        this.type = type;
    }

    public static <E extends Enum<E>> LocalizedEnumCodec<E> of(Class<E> type) {
        return new LocalizedEnumCodec<>(type);
    }

    @Override
    public LocalizedEnum<E> read(FileConfig config, String path) throws CodecReadException {
        Map<E, String> localeMap = new HashMap<>();

        Stream.of(this.type.getEnumConstants()).forEach(key -> {
            String def = StringUtil.capitalizeUnderscored(key.name());
            String text = config.getOrSet(path + "." + key.name(), ConfigCodecs.STRING, def);
            localeMap.put(key, text);
        });

        return new LocalizedEnum<>(localeMap);
    }

    @Override
    public void write(FileConfig config, String path, LocalizedEnum<E> value) {
        value.getLocalizedKeys().forEach((key, localizedValue) -> {
            config.set(path + "." + key.name(), localizedValue);
        });
    }
}
