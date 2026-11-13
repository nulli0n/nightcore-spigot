package su.nightexpress.engine0.text.layout;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.nightcore.util.placeholder.PlaceholderContext;

@NullMarked
public record LayoutComponent(String condition, String format, @Nullable String fallback) {

    public static LayoutComponent of(String condition, String format, @Nullable String fallback) {
        return new LayoutComponent(condition, format, fallback);
    }

    public static LayoutComponent of(String condition, String format) {
        return new LayoutComponent(condition, format, null);
    }

    public String render(PlaceholderContext dataContext) {
        String resolvedCondition = dataContext.apply(this.condition);

        // If it's null, blank, OR remains unparsed (equals the original placeholder)
        if (resolvedCondition == null || resolvedCondition.isBlank() || resolvedCondition.equals(this.condition)) {
            return this.fallback == null ? "" : this.fallback;
        }

        return this.format.replace(TextLayoutConstants.VALUE, resolvedCondition);
    }
}