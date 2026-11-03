package su.nightexpress.engine0.ui.inventory.backward;

import org.bukkit.entity.Player;
import org.jspecify.annotations.NullMarked;

@NullMarked
public interface BackwardNavigator {

    BackwardNavigator CLOSE_INVENTORY = Player::closeInventory;

    void moveBack(Player player);
}
