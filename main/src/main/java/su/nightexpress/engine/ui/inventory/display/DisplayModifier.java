package su.nightexpress.engine.ui.inventory.display;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine.ui.inventory.context.MenuContext;
import su.nightexpress.engine.ui.inventory.viewer.ViewerContext;
import su.nightexpress.nightcore.util.bukkit.NightItem;

@FunctionalInterface
@NullMarked
public interface DisplayModifier<T extends MenuContext> {

    void modify(ViewerContext<? extends T> context, NightItem item);

    @Nullable
    static <T extends MenuContext> DisplayModifier<T> combine(@Nullable DisplayModifier<? super T> first,
                                                              @Nullable DisplayModifier<? super T> second) {
        if (first == null) return second == null ? null : second::modify;
        if (second == null) return first::modify;
        return (ctx, item) -> {
            first.modify(ctx, item);
            second.modify(ctx, item);
        };
    }
}
