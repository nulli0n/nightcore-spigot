package su.nightexpress.nightcore.bridge.paper.dialog;

import com.google.gson.JsonElement;
import io.papermc.paper.connection.PlayerGameConnection;
import io.papermc.paper.event.player.PlayerCustomClickEvent;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.nbt.api.BinaryTagHolder;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.jspecify.annotations.NonNull;
import su.nightexpress.nightcore.bridge.common.NightNbtHolder;
import su.nightexpress.nightcore.bridge.dialog.DialogKeys;
import su.nightexpress.nightcore.bridge.dialog.response.DialogClickHandler;
import su.nightexpress.nightcore.bridge.dialog.response.DialogClickResult;
import su.nightexpress.nightcore.util.nbt.NbtUtil;

public class PaperDialogListener implements Listener {

    private final DialogClickHandler handler;

    public PaperDialogListener(@NonNull DialogClickHandler handler) {
        this.handler = handler;
    }

    @EventHandler(priority = EventPriority.NORMAL)
    public void onCustomClick(PlayerCustomClickEvent event) {
        if (!(event.getCommonConnection() instanceof PlayerGameConnection gameConnection)) return;

        Player player = gameConnection.getPlayer();

        Key key = event.getIdentifier();
        NamespacedKey identifier = new NamespacedKey(key.namespace(), key.value());
        if (!this.handler.shouldHandle(player, identifier)) return;

        final NightNbtHolder response;
        BinaryTagHolder tagHolder = event.getTag();
        if (tagHolder != null) {
            Object compound = NbtUtil.tagFromString(tagHolder.string());
            JsonElement converted = compound == null ? null : NbtUtil.tagToJson(compound);

            response = converted == null ? null : NightNbtHolder.fromJson(converted);
        }
        else response = null;

        DialogClickResult result = new DialogClickResult(player, identifier, response);
        this.handler.handleClick(result);
    }
}
