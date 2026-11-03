package su.nightexpress.engine0.locale.type;

import java.util.Map;

import org.jspecify.annotations.NullMarked;

@NullMarked
public class LocalizedEnum<E extends Enum<E>> {

    private final Map<E, String> localizedKeys;

    public LocalizedEnum(Map<E, String> localizedKeys) {
        this.localizedKeys = localizedKeys;
    }

    public Map<E, String> getLocalizedKeys() {
        return this.localizedKeys;
    }

    public String get(E key) {
        return this.localizedKeys.getOrDefault(key, key.name());
    }
}
