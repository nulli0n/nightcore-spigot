package su.nightexpress.engine0.ui.inventory.item;

import java.util.Arrays;

import org.bukkit.event.inventory.InventoryClickEvent;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine0.bukkit.itemstack.ItemStackTemplate;
import su.nightexpress.engine0.ui.inventory.action.ItemAction;
import su.nightexpress.engine0.ui.inventory.condition.ItemCondition;
import su.nightexpress.engine0.ui.inventory.context.MenuContext;
import su.nightexpress.engine0.ui.inventory.display.DisplayModifier;
import su.nightexpress.engine0.ui.inventory.item.builder.ButtonItemBuilder;
import su.nightexpress.engine0.ui.inventory.item.builder.CustomItemBuilder;
import su.nightexpress.engine0.ui.inventory.viewer.InventoryViewer;
import su.nightexpress.engine0.ui.inventory.viewer.ViewerContext;

@NullMarked
public final class MenuItem<T extends MenuContext> {

    private final ItemType          type;
    private final ItemStackTemplate icon;
    private final int[]             slots;

    private final @Nullable ItemAction<? super T>      action;
    private final @Nullable ItemCondition<? super T>   condition;
    private final @Nullable DisplayModifier<? super T> displayModifier;

    public MenuItem(ItemType type,
                    ItemStackTemplate icon,
                    int[] slots,
                    @Nullable ItemAction<? super T> action,
                    @Nullable ItemCondition<? super T> condition,
                    @Nullable DisplayModifier<? super T> displayModifier) {
        this.type = type;
        this.icon = icon;
        this.slots = Arrays.copyOf(slots, slots.length);
        this.action = action;
        this.condition = condition;
        this.displayModifier = displayModifier;
    }

    public static <T extends MenuContext> ButtonItemBuilder<T> button(ItemStackTemplate icon) {
        return new ButtonItemBuilder<>(icon);
    }

    public static <T extends MenuContext> CustomItemBuilder<T> custom(ItemStackTemplate icon) {
        return new CustomItemBuilder<>(icon);
    }

    public void performAction(InventoryViewer<T> viewer, ViewerContext<T> context, InventoryClickEvent event) {
        if (this.action != null) {
            this.action.execute(viewer, context, event);
        }
    }

    public boolean hasAction() {
        return this.action != null;
    }

    public boolean isVisibleFor(InventoryViewer<T> viewer, ViewerContext<T> context) {
        return this.condition == null || this.condition.canSeenBy(viewer, context);
    }

    public ItemType getType() {
        return this.type;
    }

    public ItemStackTemplate getIcon() {
        return this.icon;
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