package su.nightexpress.engine0.locale.type;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

@NullMarked
public record LocalizedButton(String label, @Nullable String tooltip) {

}
