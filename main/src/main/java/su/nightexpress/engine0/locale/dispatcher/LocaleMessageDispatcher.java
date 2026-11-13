package su.nightexpress.engine0.locale.dispatcher;

import java.util.Collection;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine0.bukkit.title.BukkitTitle;
import su.nightexpress.engine0.dispatcher.MessageDispatchRequest;
import su.nightexpress.engine0.dispatcher.MessageDispatcher;
import su.nightexpress.engine0.dispatcher.Prefixed;
import su.nightexpress.engine0.locale.type.LocalizedMessage;
import su.nightexpress.nightcore.bridge.wrap.NightSound;
import su.nightexpress.nightcore.util.Players;
import su.nightexpress.nightcore.util.bridge.wrapper.NightComponent;
import su.nightexpress.nightcore.util.placeholder.PlaceholderContext;

@NullMarked
public class LocaleMessageDispatcher implements MessageDispatcher {

    private final @Nullable Prefixed prefix;

    public LocaleMessageDispatcher() {
        this(null);
    }

    public LocaleMessageDispatcher(@Nullable Prefixed prefix) {
        this.prefix = prefix;
    }

    @Override
    public void dispatch(MessageDispatchRequest request) {
        LocalizedMessage message = request.message();
        if (!message.isEnabled()) return;

        Collection<? extends CommandSender> targets = request.targets();
        if (targets.isEmpty()) return;

        String prefixToUse = request.resolvePrefix(this.prefix);
        PlaceholderContext context = request.context();
        MessageData data = MessageData.of(message, context, prefixToUse);

        NightComponent chatMessageComponent = data.chatMessage();
        NightComponent titleComponent = data.title();
        NightComponent subtitleComponent = data.subtitle();
        NightComponent actionBarComponent = data.actionBar();

        BukkitTitle.Times titleTimes = data.titleTimes();
        NightSound sound = data.sound();

        targets.forEach(target -> {
            if (chatMessageComponent != null) {
                Players.sendMessage(target, chatMessageComponent);
            }

            if (target instanceof Player player) {
                if (actionBarComponent != null) {
                    Players.sendActionBar(player, actionBarComponent);
                }
                if (titleComponent != null && subtitleComponent != null && titleTimes != null) {
                    Players.sendTitle(player, titleComponent, subtitleComponent, titleTimes);
                }
                if (sound != null) {
                    sound.play(player);
                }
            }
        });
    }
}
