package su.nightexpress.engine0.locale.factory;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.locale.LocaleDef;
import su.nightexpress.engine0.locale.codec.LocalizedEnumCodec;
import su.nightexpress.engine0.locale.type.LocalizedEnum;
import su.nightexpress.nightcore.util.StringUtil;

@NullMarked
public final class LocalizedEnums {

    private LocalizedEnums() {
    }

    public static <E extends Enum<E>> LocaleDef<LocalizedEnum<E>> of(Class<E> enumClass) {
        return of(enumClass, value -> StringUtil.capitalizeUnderscored(value.name()));
    }

    public static <E extends Enum<E>> LocaleDef<LocalizedEnum<E>> of(Class<E> enumClass,
                                                                     Function<E, String> defaultTranslator) {
        Map<E, String> localizedKeys = new HashMap<>();
        LocalizedEnumCodec<E> codec = LocalizedEnumCodec.of(enumClass);

        for (E value : enumClass.getEnumConstants()) {
            String translated = defaultTranslator.apply(value);
            localizedKeys.put(value, translated);
        }

        return new LocaleDef<>(new LocalizedEnum<>(localizedKeys), codec);
    }
}
