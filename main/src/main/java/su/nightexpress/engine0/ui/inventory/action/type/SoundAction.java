package su.nightexpress.engine0.ui.inventory.action.type;

import org.bukkit.event.inventory.InventoryClickEvent;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.ui.inventory.action.ActionKeys;
import su.nightexpress.engine0.ui.inventory.context.MenuContext;
import su.nightexpress.engine0.ui.inventory.viewer.InventoryViewer;
import su.nightexpress.engine0.ui.inventory.viewer.ViewerContext;
import su.nightexpress.nightcore.bridge.wrap.NightSound;

@NullMarked
public record SoundAction(boolean enabled, NightSound sound) implements KeyedAction<MenuContext> {

    @Override
    public String getKey() {
        return ActionKeys.SOUND;
    }

    @Override
    public void execute(InventoryViewer<? extends MenuContext> viewer,
                        ViewerContext<? extends MenuContext> context,
                        InventoryClickEvent event) {
        if (!this.enabled) return;

        this.sound.play(viewer.getPlayer());
    }
}
