package su.nightexpress.engine0.ui.inventory.item.builder;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine0.bukkit.itemstack.ItemStackTemplate;
import su.nightexpress.engine0.ui.inventory.action.ItemAction;
import su.nightexpress.engine0.ui.inventory.condition.ItemCondition;
import su.nightexpress.engine0.ui.inventory.context.MenuContext;
import su.nightexpress.engine0.ui.inventory.display.DisplayModifier;
import su.nightexpress.engine0.ui.inventory.item.ItemType;
import su.nightexpress.engine0.ui.inventory.item.MenuItem;

@NullMarked
public abstract class AbstractMenuItemBuilder<T extends MenuContext, B extends AbstractMenuItemBuilder<T, B>> {

    protected final ItemType          type;
    protected final ItemStackTemplate icon;
    protected int[]                   slots = new int[0];

    protected @Nullable ItemAction<? super T>      action;
    protected @Nullable ItemCondition<? super T>   condition;
    protected @Nullable DisplayModifier<? super T> displayModifier;

    protected AbstractMenuItemBuilder(ItemType type, ItemStackTemplate icon) {
        this.type = type;
        this.icon = icon;
    }

    protected abstract B self();

    public B slots(int... slots) {
        this.slots = slots;
        return this.self();
    }

    public MenuItem<T> build() {
        return new MenuItem<>(this.type, this.icon, this.slots, this.action, this.condition, this.displayModifier);
    }
}