package su.nightexpress.engine.dispatcher;

import java.util.Collection;

import org.bukkit.command.CommandSender;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.locale.type.LocalizedMessage;
import su.nightexpress.engine.placeholder.PlaceholderApplier;
import su.nightexpress.nightcore.util.placeholder.PlaceholderContext;

@NullMarked
public interface MessageDispatcher {

    void send(LocalizedMessage message, CommandSender target);

    void send(LocalizedMessage message, CommandSender target, PlaceholderApplier applier);

    void send(LocalizedMessage message, CommandSender target, PlaceholderContext context);

    void send(LocalizedMessage message, Prefixed prefixed, CommandSender target);

    void send(LocalizedMessage message, Prefixed prefixed, CommandSender target, PlaceholderApplier applier);

    void send(LocalizedMessage message, Prefixed prefixed, CommandSender target, PlaceholderContext context);

    void send(LocalizedMessage message, Collection<? extends CommandSender> targets);

    void send(LocalizedMessage message, Collection<? extends CommandSender> targets, PlaceholderApplier applier);

    void send(LocalizedMessage message, Collection<? extends CommandSender> targets, PlaceholderContext context);

    void send(LocalizedMessage message, Prefixed prefixed, Collection<? extends CommandSender> targets);

    void send(LocalizedMessage message, Prefixed prefixed, Collection<? extends CommandSender> targets,
              PlaceholderApplier applier);

    void send(LocalizedMessage message, Prefixed prefixed, Collection<? extends CommandSender> targets,
              PlaceholderContext context);

    void broadcast(LocalizedMessage message);

    void broadcast(LocalizedMessage message, PlaceholderApplier applier);

    void broadcast(LocalizedMessage message, PlaceholderContext context);

    void broadcast(LocalizedMessage message, Prefixed prefixed);

    void broadcast(LocalizedMessage message, Prefixed prefixed, PlaceholderApplier applier);

    void broadcast(LocalizedMessage message, Prefixed prefixed, PlaceholderContext context);
}
