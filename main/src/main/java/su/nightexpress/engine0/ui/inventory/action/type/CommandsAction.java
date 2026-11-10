package su.nightexpress.engine0.ui.inventory.action.type;

import java.util.List;
import java.util.Map;

import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.ui.inventory.action.ActionKeys;
import su.nightexpress.engine0.ui.inventory.context.MenuContext;
import su.nightexpress.engine0.ui.inventory.viewer.InventoryViewer;
import su.nightexpress.engine0.ui.inventory.viewer.ViewerContext;
import su.nightexpress.nightcore.util.Players;

@NullMarked
public record CommandsAction<T extends MenuContext>(Map<ClickType, List<String>> commandMap) implements KeyedAction<T> {

    @Override
    public String getKey() {
        return ActionKeys.COMMANDS;
    }

    @Override
    public void execute(InventoryViewer<? extends T> viewer, ViewerContext<? extends T> context,
                        InventoryClickEvent event) {
        ClickType type = event.getClick();
        List<String> commands = this.commandMap.get(type);
        if (commands == null) return;

        Player player = context.getPlayer();
        Players.dispatchCommands(player, commands);
    }
}
