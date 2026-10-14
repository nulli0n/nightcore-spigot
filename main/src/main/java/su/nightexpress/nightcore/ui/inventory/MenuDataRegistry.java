package su.nightexpress.nightcore.ui.inventory;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import su.nightexpress.nightcore.ui.inventory.action.MenuItemAction;
import su.nightexpress.nightcore.ui.inventory.action.NamedAction;
import su.nightexpress.nightcore.ui.inventory.condition.ItemStateCondition;
import su.nightexpress.nightcore.ui.inventory.condition.NamedCondition;
import su.nightexpress.nightcore.ui.inventory.item.DisplayModifier;
import su.nightexpress.nightcore.ui.inventory.display.NamedDisplayModifier;
import java.util.HashMap;
import java.util.Map;

public class MenuDataRegistry {

    private final Map<String, MenuItemAction>     actionRegistry;
    private final Map<String, ItemStateCondition> conditionRegistry;
    private final Map<String, DisplayModifier>    displayModifierRegistry;

    public MenuDataRegistry() {
        this.actionRegistry = new HashMap<>();
        this.conditionRegistry = new HashMap<>();
        this.displayModifierRegistry = new HashMap<>();
    }

    public void registerAction(@NonNull NamedAction action) {
        this.registerAction(action.name(), action);
    }

    public void registerAction(@NonNull String id, @NonNull MenuItemAction action) {
        this.actionRegistry.put(id, action);
    }

    @Nullable
    public MenuItemAction getAction(@NonNull String id) {
        return this.actionRegistry.get(id);
    }


    public void registerCondition(@NonNull NamedCondition condition) {
        this.registerCondition(condition.name(), condition);
    }

    public void registerCondition(@NonNull String id, @NonNull ItemStateCondition condition) {
        this.conditionRegistry.put(id, condition);
    }

    @Nullable
    public ItemStateCondition getCondition(@NonNull String id) {
        return this.conditionRegistry.get(id);
    }


    public void registerDisplayModifier(@NonNull NamedDisplayModifier modifier) {
        this.registerDisplayModifier(modifier.name(), modifier);
    }

    public void registerDisplayModifier(@NonNull String id, @NonNull DisplayModifier modifier) {
        this.displayModifierRegistry.put(id, modifier);
    }

    @Nullable
    public DisplayModifier getDisplayModifier(@NonNull String id) {
        return this.displayModifierRegistry.get(id);
    }

    @NonNull
    public Map<String, MenuItemAction> getActionRegistry() {
        return this.actionRegistry;
    }

    @NonNull
    public Map<String, ItemStateCondition> getConditionRegistry() {
        return this.conditionRegistry;
    }

    @NonNull
    public Map<String, DisplayModifier> getDisplayModifierRegistry() {
        return this.displayModifierRegistry;
    }
}
