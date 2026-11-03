package su.nightexpress.engine0.ui.inventory.display;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine0.ui.inventory.context.MenuContext;
import su.nightexpress.engine0.ui.inventory.item.ItemRenderContext;
import su.nightexpress.engine0.ui.inventory.viewer.ViewerContext;

@FunctionalInterface
@NullMarked
public interface DisplayModifier<T extends MenuContext> {

    void modify(ViewerContext<? extends T> context, ItemRenderContext renderContext);

    @Nullable
    static <T extends MenuContext> DisplayModifier<T> combine(@Nullable DisplayModifier<? super T> first,
                                                              @Nullable DisplayModifier<? super T> second) {
        if (first == null) return second == null ? null : second::modify;
        if (second == null) return first::modify;
        return (ctx, renderContext) -> {
            first.modify(ctx, renderContext);
            second.modify(ctx, renderContext);
        };
    }
}
