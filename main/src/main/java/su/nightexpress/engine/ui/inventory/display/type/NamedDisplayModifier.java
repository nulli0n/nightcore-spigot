package su.nightexpress.engine.ui.inventory.display.type;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.ui.inventory.Named;
import su.nightexpress.engine.ui.inventory.context.MenuContext;
import su.nightexpress.engine.ui.inventory.display.DisplayModifier;
import su.nightexpress.engine.ui.inventory.viewer.ViewerContext;
import su.nightexpress.nightcore.util.bukkit.NightItem;

@NullMarked
public record NamedDisplayModifier<T extends MenuContext>(String name,
                                                          DisplayModifier<T> modifier) implements DisplayModifier<T>, Named {

    @Override
    public void modify(ViewerContext<? extends T> context, NightItem item) {
        this.modifier.modify(context, item);
    }
}
