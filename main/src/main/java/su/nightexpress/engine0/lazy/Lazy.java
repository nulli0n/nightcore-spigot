package su.nightexpress.engine0.lazy;

import org.jspecify.annotations.NullMarked;

@NullMarked
public interface Lazy<T> {

    T get();
}