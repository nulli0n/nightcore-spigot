package su.nightexpress.engine.text;

import org.jspecify.annotations.NullMarked;

@NullMarked
public interface StringReference {

    String get();

    static StringReference of(String value) {
        return () -> value;
    }
}
