package su.nightexpress.engine0.ui.inventory.action.type;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.ui.inventory.action.ActionContext;
import su.nightexpress.engine0.ui.inventory.action.ActionKeys;
import su.nightexpress.engine0.ui.inventory.context.MenuContext;
import su.nightexpress.engine0.ui.inventory.viewer.InventoryViewer;
import su.nightexpress.nightcore.bridge.wrap.NightSound;

@NullMarked
public record SoundAction(boolean enabled, NightSound sound) implements KeyedAction<MenuContext> {

    @Override
    public String getKey() {
        return ActionKeys.SOUND;
    }

    @Override
    public void execute(InventoryViewer<? extends MenuContext> viewer,
                        ActionContext<? extends MenuContext> context) {
        if (!this.enabled) return;

        this.sound.play(viewer.getPlayer());
    }
}
