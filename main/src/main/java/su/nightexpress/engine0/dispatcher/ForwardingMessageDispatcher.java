package su.nightexpress.engine0.dispatcher;

import java.util.Collection;

import org.bukkit.command.CommandSender;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.locale.type.LocalizedMessage;
import su.nightexpress.engine0.placeholder.PlaceholderApplier;
import su.nightexpress.nightcore.util.placeholder.PlaceholderContext;

@NullMarked
public abstract class ForwardingMessageDispatcher implements MessageDispatcher {

    protected abstract MessageDispatcher getDelegate();

    public void send(LocalizedMessage message, CommandSender target) {
        getDelegate().send(message, target);
    }

    public void send(LocalizedMessage message, CommandSender target, PlaceholderApplier applier) {
        getDelegate().send(message, target, applier);
    }

    public void send(LocalizedMessage message, CommandSender target, PlaceholderContext context) {
        getDelegate().send(message, target, context);
    }

    public void send(LocalizedMessage message, Prefixed prefixed, CommandSender target) {
        getDelegate().send(message, prefixed, target);
    }

    public void send(LocalizedMessage message, Prefixed prefixed, CommandSender target, PlaceholderApplier applier) {
        getDelegate().send(message, prefixed, target, applier);
    }

    public void send(LocalizedMessage message, Prefixed prefixed, CommandSender target, PlaceholderContext context) {
        getDelegate().send(message, prefixed, target, context);
    }

    public void send(LocalizedMessage message, Collection<? extends CommandSender> targets) {
        getDelegate().send(message, targets);
    }

    public void send(LocalizedMessage message, Collection<? extends CommandSender> targets,
                     PlaceholderApplier applier) {
        getDelegate().send(message, targets, applier);
    }

    public void send(LocalizedMessage message, Collection<? extends CommandSender> targets,
                     PlaceholderContext context) {
        getDelegate().send(message, targets, context);
    }

    public void send(LocalizedMessage message, Prefixed prefixed, Collection<? extends CommandSender> targets) {
        getDelegate().send(message, prefixed, targets);
    }

    public void send(LocalizedMessage message, Prefixed prefixed, Collection<? extends CommandSender> targets,
                     PlaceholderApplier applier) {
        getDelegate().send(message, prefixed, targets, applier);
    }

    public void send(LocalizedMessage message, Prefixed prefixed, Collection<? extends CommandSender> targets,
                     PlaceholderContext context) {
        getDelegate().send(message, prefixed, targets, context);
    }

    public void broadcast(LocalizedMessage message) {
        getDelegate().broadcast(message);
    }

    public void broadcast(LocalizedMessage message, PlaceholderApplier applier) {
        getDelegate().broadcast(message, applier);
    }

    public void broadcast(LocalizedMessage message, PlaceholderContext context) {
        getDelegate().broadcast(message, context);
    }

    public void broadcast(LocalizedMessage message, Prefixed prefixed) {
        getDelegate().broadcast(message, prefixed);
    }

    public void broadcast(LocalizedMessage message, Prefixed prefixed, PlaceholderApplier applier) {
        getDelegate().broadcast(message, prefixed, applier);
    }

    public void broadcast(LocalizedMessage message, Prefixed prefixed, PlaceholderContext context) {
        getDelegate().broadcast(message, prefixed, context);
    }
}
