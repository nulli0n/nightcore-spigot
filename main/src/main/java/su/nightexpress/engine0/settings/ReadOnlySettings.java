package su.nightexpress.engine0.settings;

import org.jspecify.annotations.NullMarked;

@NullMarked
public interface ReadOnlySettings<T> {

    T get();
}
