package su.nightexpress.engine.ui.inventory.display.type;

import java.util.List;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.ui.inventory.context.MenuContext;
import su.nightexpress.engine.ui.inventory.display.DisplayModifier;
import su.nightexpress.engine.ui.inventory.item.ItemRenderContext;
import su.nightexpress.engine.ui.inventory.viewer.ViewerContext;

@NullMarked
public record CompositeDisplayModifier<T extends MenuContext>(List<DisplayModifier<? super T>> modifiers) implements DisplayModifier<T> {

    @Override
    public void modify(ViewerContext<? extends T> context, ItemRenderContext renderContext) {
        this.modifiers.forEach(modifier -> modifier.modify(context, renderContext));
    }
}
