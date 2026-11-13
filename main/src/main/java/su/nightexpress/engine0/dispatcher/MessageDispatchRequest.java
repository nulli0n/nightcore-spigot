package su.nightexpress.engine0.dispatcher;

import java.util.Collection;
import java.util.List;

import org.bukkit.command.CommandSender;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine0.locale.type.LocalizedMessage;
import su.nightexpress.nightcore.util.placeholder.PlaceholderContext;

@NullMarked
public record MessageDispatchRequest(LocalizedMessage message,
                                     Collection<? extends CommandSender> targets,
                                     PlaceholderContext context,
                                     boolean overridePrefix,
                                     @Nullable Prefixed customPrefix) {

    public MessageDispatchRequest {
        targets = List.copyOf(targets);
    }

    /**
     * Resolves the effective prefix to be used for this dispatch request.
     * If the override flag is set, the custom prefix is used (even if it is null),
     * otherwise the provided default prefix is used.
     * Returns the string representation of the effective prefix, or null if none is applicable.
     */
    public @Nullable String resolvePrefix(@Nullable Prefixed defaultPrefix) {
        Prefixed effective = this.overridePrefix ? this.customPrefix : defaultPrefix;
        return effective == null ? null : effective.getPrefix();
    }
}