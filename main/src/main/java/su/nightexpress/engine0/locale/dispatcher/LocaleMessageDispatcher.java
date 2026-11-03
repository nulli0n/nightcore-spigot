package su.nightexpress.engine0.locale.dispatcher;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine0.bukkit.title.BukkitTitle;
import su.nightexpress.engine0.dispatcher.MessageDispatcher;
import su.nightexpress.engine0.dispatcher.Prefixed;
import su.nightexpress.engine0.locale.type.LocalizedMessage;
import su.nightexpress.engine0.placeholder.PlaceholderApplier;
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

    private Set<CommandSender> allPlayersWithConsole() {
        Set<CommandSender> playersWithConsole = new HashSet<>(Bukkit.getOnlinePlayers());
        playersWithConsole.add(Bukkit.getConsoleSender());
        return playersWithConsole;
    }

    @Override
    public void broadcast(LocalizedMessage message) {
        this.send(message, allPlayersWithConsole());
    }

    @Override
    public void broadcast(LocalizedMessage message, PlaceholderApplier applier) {
        this.send(message, allPlayersWithConsole(), applier);
    }

    @Override
    public void broadcast(LocalizedMessage message, PlaceholderContext context) {
        this.send(message, allPlayersWithConsole(), context);
    }

    @Override
    public void broadcast(LocalizedMessage message, Prefixed prefixed) {
        this.send(message, prefixed, allPlayersWithConsole());
    }

    @Override
    public void broadcast(LocalizedMessage message, Prefixed prefixed, PlaceholderApplier applier) {
        this.send(message, prefixed, allPlayersWithConsole(), applier);
    }

    @Override
    public void broadcast(LocalizedMessage message, Prefixed prefixed, PlaceholderContext context) {
        this.send(message, prefixed, allPlayersWithConsole(), context);
    }

    @Override
    public void send(LocalizedMessage message, CommandSender target) {
        this.send(message, Collections.singleton(target));
    }

    @Override
    public void send(LocalizedMessage message, CommandSender target, PlaceholderApplier applier) {
        this.send(message, Collections.singleton(target), applier);
    }

    @Override
    public void send(LocalizedMessage message, CommandSender target, PlaceholderContext context) {
        this.send(message, Collections.singleton(target), context);
    }

    @Override
    public void send(LocalizedMessage message, Prefixed prefixed, CommandSender target) {
        this.send(message, prefixed, Collections.singleton(target));
    }

    @Override
    public void send(LocalizedMessage message, Prefixed prefixed, CommandSender target, PlaceholderApplier applier) {
        this.send(message, prefixed, Collections.singleton(target), applier);
    }

    @Override
    public void send(LocalizedMessage message, Prefixed prefixed, CommandSender target, PlaceholderContext context) {
        this.send(message, prefixed, Collections.singleton(target), context);
    }

    @Override
    public void send(LocalizedMessage message, Collection<? extends CommandSender> targets) {
        this.send(message, targets, PlaceholderApplier.empty());
    }

    @Override
    public void send(LocalizedMessage message, Collection<? extends CommandSender> targets,
                     PlaceholderApplier applier) {
        PlaceholderContext context = PlaceholderContext.builder().apply(applier).build();

        this.send(message, targets, context);
    }

    @Override
    public void send(LocalizedMessage message, Collection<? extends CommandSender> targets,
                     PlaceholderContext context) {
        this.sendWithPrefix(message, this.prefix, targets, context);
    }

    @Override
    public void send(LocalizedMessage message, Prefixed prefixed, Collection<? extends CommandSender> targets) {
        this.send(message, prefixed, targets, PlaceholderApplier.empty());
    }

    @Override
    public void send(LocalizedMessage message, Prefixed prefixed, Collection<? extends CommandSender> targets,
                     PlaceholderApplier applier) {
        PlaceholderContext context = PlaceholderContext.builder().apply(applier).build();

        this.sendWithPrefix(message, prefixed, targets, context);
    }

    @Override
    public void send(LocalizedMessage message, Prefixed prefixed, Collection<? extends CommandSender> targets,
                     PlaceholderContext context) {
        this.sendWithPrefix(message, prefixed, targets, context);
    }

    private void sendWithPrefix(LocalizedMessage message,
                                @Nullable Prefixed prefixed,
                                Collection<? extends CommandSender> targets,
                                PlaceholderContext context) {
        if (!message.isEnabled()) return;
        if (targets.isEmpty()) return;

        String prefix = prefixed == null ? null : prefixed.getPrefix();
        MessageData data = MessageData.of(message, context, prefix);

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
