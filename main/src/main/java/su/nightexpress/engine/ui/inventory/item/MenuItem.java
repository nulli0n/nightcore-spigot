package su.nightexpress.engine.ui.inventory.item;

import java.util.Arrays;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine.ui.inventory.action.ActionContext;
import su.nightexpress.engine.ui.inventory.action.ItemAction;
import su.nightexpress.engine.ui.inventory.condition.ItemCondition;
import su.nightexpress.engine.ui.inventory.context.MenuContext;
import su.nightexpress.engine.ui.inventory.display.DisplayModifier;
import su.nightexpress.engine.ui.inventory.item.builder.ButtonItemBuilder;
import su.nightexpress.engine.ui.inventory.item.builder.CustomItemBuilder;
import su.nightexpress.engine.ui.inventory.viewer.InventoryViewer;
import su.nightexpress.engine.ui.inventory.viewer.ViewerContext;
import su.nightexpress.nightcore.util.bukkit.NightItem;

@NullMarked
public final class MenuItem<T extends MenuContext> {

    private final ItemType  type;
    private final NightItem icon;
    private final int[]     slots;

    private final @Nullable ItemAction<? super T>      action;
    private final @Nullable ItemCondition<? super T>   condition;
    private final @Nullable DisplayModifier<? super T> displayModifier;

    public MenuItem(ItemType type,
                    NightItem icon,
                    int[] slots,
                    @Nullable ItemAction<? super T> action,
                    @Nullable ItemCondition<? super T> condition,
                    @Nullable DisplayModifier<? super T> displayModifier) {
        this.type = type;
        this.icon = icon.copy();
        this.slots = Arrays.copyOf(slots, slots.length);
        this.action = action;
        this.condition = condition;
        this.displayModifier = displayModifier;
    }

    public static <T extends MenuContext> ButtonItemBuilder<T> button(NightItem icon) {
        return new ButtonItemBuilder<>(icon);
    }

    public static <T extends MenuContext> CustomItemBuilder<T> custom(NightItem icon) {
        return new CustomItemBuilder<>(icon);
    }

    public void performAction(InventoryViewer<T> viewer, ActionContext<T> context) {
        if (this.action != null) {
            this.action.execute(viewer, context);
        }
    }

    public boolean hasAction() {
        return this.action != null;
    }

    public boolean isVisibleFor(InventoryViewer<T> viewer, ViewerContext<T> context) {
        return this.condition == null || this.condition.canSeenBy(viewer, context);
    }

    public void modifyDisplay(ViewerContext<T> context, NightItem item) {
        if (this.displayModifier != null) {
            this.displayModifier.modify(context, item);
        }
    }

    public ItemType getType() {
        return this.type;
    }

    public NightItem getIcon() {
        return this.icon.copy();
    }

    public int[] getSlots() {
        return Arrays.copyOf(this.slots, this.slots.length);
    }

    @Nullable
    public ItemAction<? super T> getAction() {
        return this.action;
    }

    @Nullable
    public ItemCondition<? super T> getCondition() {
        return this.condition;
    }

    @Nullable
    public DisplayModifier<? super T> getDisplayModifier() {
        return this.displayModifier;
    }
}