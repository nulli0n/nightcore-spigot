package su.nightexpress.engine.ui.inventory.display.type;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.ui.inventory.Named;
import su.nightexpress.engine.ui.inventory.context.MenuContext;
import su.nightexpress.engine.ui.inventory.display.DisplayModifier;
import su.nightexpress.engine.ui.inventory.item.ItemRenderContext;
import su.nightexpress.engine.ui.inventory.viewer.ViewerContext;

@NullMarked
public record NamedDisplayModifier<T extends MenuContext>(String name,
                                                          DisplayModifier<T> modifier) implements DisplayModifier<T>, Named {

    @Override
    public void modify(ViewerContext<? extends T> context, ItemRenderContext renderContext) {
        this.modifier.modify(context, renderContext);
    }
}
