package su.nightexpress.engine0.dispatcher;

import java.util.Collection;

import org.bukkit.command.CommandSender;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.locale.LocaleKey;
import su.nightexpress.engine0.locale.type.LocalizedMessage;
import su.nightexpress.engine0.placeholder.PlaceholderApplier;
import su.nightexpress.nightcore.util.placeholder.PlaceholderContext;

@NullMarked
public interface MessageDispatcher {

    // ------------ BY LOCALE KEYS ------------ //

    default void send(LocaleKey<LocalizedMessage> locale, CommandSender target) {
        this.send(locale.get(), target);
    }

    default void send(LocaleKey<LocalizedMessage> locale, CommandSender target, PlaceholderApplier applier) {
        this.send(locale.get(), target, applier);
    }

    default void send(LocaleKey<LocalizedMessage> locale, CommandSender target, PlaceholderContext context) {
        this.send(locale.get(), target, context);
    }

    default void send(LocaleKey<LocalizedMessage> locale, Prefixed prefixed, CommandSender target) {
        this.send(locale.get(), prefixed, target);
    }

    default void send(LocaleKey<LocalizedMessage> locale, Prefixed prefixed, CommandSender target,
                      PlaceholderApplier applier) {
        this.send(locale.get(), prefixed, target, applier);
    }

    default void send(LocaleKey<LocalizedMessage> locale, Prefixed prefixed, CommandSender target,
                      PlaceholderContext context) {
        this.send(locale.get(), prefixed, target, context);
    }

    default void send(LocaleKey<LocalizedMessage> locale, Collection<? extends CommandSender> targets) {
        this.send(locale.get(), targets);
    }

    default void send(LocaleKey<LocalizedMessage> locale, Collection<? extends CommandSender> targets,
                      PlaceholderApplier applier) {
        this.send(locale.get(), targets, applier);
    }

    default void send(LocaleKey<LocalizedMessage> locale, Collection<? extends CommandSender> targets,
                      PlaceholderContext context) {
        this.send(locale.get(), targets, context);
    }

    default void send(LocaleKey<LocalizedMessage> locale, Prefixed prefixed,
                      Collection<? extends CommandSender> targets) {
        this.send(locale.get(), prefixed, targets);
    }

    default void send(LocaleKey<LocalizedMessage> locale, Prefixed prefixed,
                      Collection<? extends CommandSender> targets,
                      PlaceholderApplier applier) {
        this.send(locale.get(), prefixed, targets, applier);
    }

    default void send(LocaleKey<LocalizedMessage> locale, Prefixed prefixed,
                      Collection<? extends CommandSender> targets,
                      PlaceholderContext context) {
        this.send(locale.get(), prefixed, targets, context);
    }

    default void broadcast(LocaleKey<LocalizedMessage> locale) {
        this.broadcast(locale.get());
    }

    default void broadcast(LocaleKey<LocalizedMessage> locale, PlaceholderApplier applier) {
        this.broadcast(locale.get(), applier);
    }

    default void broadcast(LocaleKey<LocalizedMessage> locale, PlaceholderContext context) {
        this.broadcast(locale.get(), context);
    }

    default void broadcast(LocaleKey<LocalizedMessage> locale, Prefixed prefixed) {
        this.broadcast(locale.get(), prefixed);
    }

    default void broadcast(LocaleKey<LocalizedMessage> locale, Prefixed prefixed, PlaceholderApplier applier) {
        this.broadcast(locale.get(), prefixed, applier);
    }

    default void broadcast(LocaleKey<LocalizedMessage> locale, Prefixed prefixed, PlaceholderContext context) {
        this.broadcast(locale.get(), prefixed, context);
    }

    // ------------ BY LOCALIZED MESSAGES ------------ //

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
