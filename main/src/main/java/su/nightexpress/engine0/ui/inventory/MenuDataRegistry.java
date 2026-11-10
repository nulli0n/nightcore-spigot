package su.nightexpress.engine0.ui.inventory;

import java.util.HashMap;
import java.util.Map;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine0.ui.inventory.action.ActionKeys;
import su.nightexpress.engine0.ui.inventory.action.ItemAction;
import su.nightexpress.engine0.ui.inventory.action.ItemActions;
import su.nightexpress.engine0.ui.inventory.action.codec.CommandsActionCodec;
import su.nightexpress.engine0.ui.inventory.action.codec.NamedActionCodec;
import su.nightexpress.engine0.ui.inventory.action.codec.SoundActionCodec;
import su.nightexpress.engine0.ui.inventory.action.type.KeyedAction;
import su.nightexpress.engine0.ui.inventory.action.type.NamedAction;
import su.nightexpress.engine0.ui.inventory.condition.ItemCondition;
import su.nightexpress.engine0.ui.inventory.condition.ItemConditions;
import su.nightexpress.engine0.ui.inventory.condition.type.NamedCondition;
import su.nightexpress.engine0.ui.inventory.context.MenuContext;
import su.nightexpress.engine0.ui.inventory.display.DisplayModifier;
import su.nightexpress.engine0.ui.inventory.display.DisplayModifiers;
import su.nightexpress.engine0.ui.inventory.display.type.NamedDisplayModifier;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;

@NullMarked
public class MenuDataRegistry<T extends MenuContext> {

    private final Map<String, NamedAction<? super T>>                        actions;
    private final Map<String, ConfigCodec<? extends KeyedAction<? super T>>> actionCodecs;

    private final Map<String, ItemCondition<? super T>>   conditions;
    private final Map<String, DisplayModifier<? super T>> modifiers;

    public MenuDataRegistry() {
        this.actions = new HashMap<>();
        this.actionCodecs = new HashMap<>();
        this.conditions = new HashMap<>();
        this.modifiers = new HashMap<>();
    }

    public void registerDefaults() {
        this.registerActionCodec(ActionKeys.TYPE, new NamedActionCodec<>(this));
        this.registerActionCodec(ActionKeys.COMMANDS, CommandsActionCodec.INSTANCE);
        this.registerActionCodec(ActionKeys.SOUND, SoundActionCodec.INSTANCE);

        this.registerAction(ItemActions.NEXT_PAGE);
        this.registerAction(ItemActions.PREVIOUS_PAGE);
        this.registerAction(ItemActions.CLOSE);

        this.registerCondition(ItemConditions.NEXT_PAGE);
        this.registerCondition(ItemConditions.PREVIOUS_PAGE);

        this.registerDisplayModifier(DisplayModifiers.VIEWER_SKULL);
    }

    public void registerAction(NamedAction<? super T> action) {
        this.actions.put(action.name(), action);
    }

    public void registerAction(String id, ItemAction<? super T> action) {
        this.registerAction(new NamedAction<>(id, action));
    }

    public @Nullable NamedAction<? super T> getAction(String id) {
        return this.actions.get(id);
    }

    public void registerActionCodec(String id, ConfigCodec<? extends KeyedAction<? super T>> codec) {
        this.actionCodecs.put(id, codec);
    }

    public @Nullable ConfigCodec<? extends KeyedAction<? super T>> getActionCodec(String id) {
        return this.actionCodecs.get(id);
    }

    public void registerCondition(NamedCondition<? super T> condition) {
        this.registerCondition(condition.name(), condition);
    }

    public void registerCondition(String id, ItemCondition<? super T> condition) {
        this.conditions.put(id, condition);
    }

    @Nullable
    public ItemCondition<? super T> getCondition(String id) {
        return this.conditions.get(id);
    }


    public void registerDisplayModifier(NamedDisplayModifier<? super T> modifier) {
        this.registerDisplayModifier(modifier.name(), modifier);
    }

    public void registerDisplayModifier(String id, DisplayModifier<? super T> modifier) {
        this.modifiers.put(id, modifier);
    }

    @Nullable
    public DisplayModifier<? super T> getDisplayModifier(String id) {
        return this.modifiers.get(id);
    }


    public Map<String, NamedAction<? super T>> getActions() {
        return this.actions;
    }

    public Map<String, ItemCondition<? super T>> getConditions() {
        return this.conditions;
    }

    public Map<String, DisplayModifier<? super T>> getModifiers() {
        return this.modifiers;
    }
}
