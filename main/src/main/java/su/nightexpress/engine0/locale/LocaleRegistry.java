package su.nightexpress.engine0.locale;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.jspecify.annotations.NullMarked;

@NullMarked
public class LocaleRegistry {

    private final List<LocaleKey<?>> registeredKeys;

    public LocaleRegistry() {
        this.registeredKeys = new ArrayList<>();
    }

    public void clear() {
        this.registeredKeys.clear();
    }

    public List<LocaleKey<?>> getRegisteredKeys() {
        return Collections.unmodifiableList(this.registeredKeys);
    }

    public void register(LocaleNamespace namespace) {
        this.registerAll(namespace.getKeys());
    }

    public <T> void register(LocaleKey<T> key) {
        this.registeredKeys.add(key);
    }

    public void registerAll(List<LocaleKey<?>> keys) {
        this.registeredKeys.addAll(keys);
    }
}
