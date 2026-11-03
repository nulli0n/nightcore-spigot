package su.nightexpress.engine0.ui.inventory.item.builder;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine0.bukkit.itemstack.ItemStackTemplate;
import su.nightexpress.engine0.ui.inventory.action.type.KeyedAction;
import su.nightexpress.engine0.ui.inventory.condition.type.NamedCondition;
import su.nightexpress.engine0.ui.inventory.context.MenuContext;
import su.nightexpress.engine0.ui.inventory.display.type.NamedDisplayModifier;
import su.nightexpress.engine0.ui.inventory.item.ItemType;

@NullMarked
public final class CustomItemBuilder<T extends MenuContext> extends AbstractMenuItemBuilder<T, CustomItemBuilder<T>> {

    public CustomItemBuilder(ItemStackTemplate icon) {
        super(ItemType.CUSTOM, icon);
    }

    @Override
    protected CustomItemBuilder<T> self() {
        return this;
    }

    public CustomItemBuilder<T> action(@Nullable KeyedAction<? super T> action) {
        this.action = action;
        return this;
    }

    public CustomItemBuilder<T> condition(@Nullable NamedCondition<? super T> condition) {
        this.condition = condition;
        return this;
    }

    public CustomItemBuilder<T> displayModifier(@Nullable NamedDisplayModifier<? super T> displayModifier) {
        this.displayModifier = displayModifier;
        return this;
    }
}