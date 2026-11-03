package su.nightexpress.engine0.locale.type;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.text.StringReference;

@NullMarked
public record LocalizedLabel(String label) implements StringReference {

    @Override
    public String get() {
        return this.label;
    }
}
