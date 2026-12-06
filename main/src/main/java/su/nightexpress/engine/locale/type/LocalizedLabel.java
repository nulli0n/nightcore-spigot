package su.nightexpress.engine.locale.type;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.text.StringReference;

@NullMarked
public record LocalizedLabel(String label) implements StringReference {

    @Override
    public String get() {
        return this.label;
    }
}
