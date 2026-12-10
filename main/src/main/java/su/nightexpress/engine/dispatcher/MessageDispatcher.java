package su.nightexpress.engine.dispatcher;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.action.ActionResult;
import su.nightexpress.engine.locale.LocaleKey;
import su.nightexpress.engine.locale.type.LocalizedMessage;
import su.nightexpress.engine.placeholder.PlaceholderApplier;
import su.nightexpress.engine.service.PluginAPI;

@NullMarked
public interface MessageDispatcher extends PluginAPI {

    void dispatch(MessageDispatchRequest request);

    default boolean handleFeedback(Player player, ActionResult result) {
        return result.handleFeedback((locale, ctx) -> this.prepare(locale).with(ctx).send(player));
    }

    default MessageCall<?> prepare(LocaleKey<LocalizedMessage> locale) {
        return this.prepare(locale.get());
    }

    default MessageCall<?> prepare(LocalizedMessage message) {
        return new MessageCall<>(this, message);
    }

    default void send(LocaleKey<LocalizedMessage> locale, CommandSender target) {
        this.prepare(locale).send(target);
    }

    default void send(LocaleKey<LocalizedMessage> locale, CommandSender target, PlaceholderApplier applier) {
        this.prepare(locale).with(applier).send(target);
    }

    default void broadcast(LocaleKey<LocalizedMessage> locale) {
        this.prepare(locale).broadcast();
    }
}
