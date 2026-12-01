package su.nightexpress.nightcore.bridge.dialog.response;

import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.jspecify.annotations.NullMarked;

@NullMarked
public interface DialogClickHandler {

    boolean shouldHandle(Player player, NamespacedKey identifier);

    void handleClick(DialogClickResult result);
}
