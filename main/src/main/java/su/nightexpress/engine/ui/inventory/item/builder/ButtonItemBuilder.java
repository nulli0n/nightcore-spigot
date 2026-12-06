package su.nightexpress.engine.ui.inventory.item.builder;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine.bukkit.itemstack.ItemStackTemplate;
import su.nightexpress.engine.ui.inventory.action.ItemAction;
import su.nightexpress.engine.ui.inventory.condition.ItemCondition;
import su.nightexpress.engine.ui.inventory.context.MenuContext;
import su.nightexpress.engine.ui.inventory.display.DisplayModifier;
import su.nightexpress.engine.ui.inventory.item.ItemType;

@NullMarked
public final class ButtonItemBuilder<T extends MenuContext> extends AbstractMenuItemBuilder<T, ButtonItemBuilder<T>> {

    public ButtonItemBuilder(ItemStackTemplate icon) {
        super(ItemType.BUTTON, icon);
    }

    @Override
    protected ButtonItemBuilder<T> self() {
        return this;
    }

    public ButtonItemBuilder<T> action(@Nullable ItemAction<? super T> action) {
        this.action = action;
        return this;
    }

    public ButtonItemBuilder<T> condition(@Nullable ItemCondition<? super T> condition) {
        this.condition = condition;
        return this;
    }

    public ButtonItemBuilder<T> displayModifier(@Nullable DisplayModifier<? super T> displayModifier) {
        this.displayModifier = displayModifier;
        return this;
    }
}