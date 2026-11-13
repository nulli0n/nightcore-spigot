package su.nightexpress.engine0.dispatcher;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;

import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine0.locale.type.LocalizedMessage;
import su.nightexpress.engine0.placeholder.PlaceholderApplier;
import su.nightexpress.nightcore.util.placeholder.PlaceholderContext;

@NullMarked
public class MessageCall<B extends MessageCall<B>> {

    private final MessageDispatcher        dispatcher;
    private final LocalizedMessage         message;
    private final List<PlaceholderApplier> appliers;

    private @Nullable Prefixed customPrefix;

    private boolean useCustomPrefix;

    public MessageCall(MessageDispatcher dispatcher, LocalizedMessage message) {
        this.dispatcher = dispatcher;
        this.message = message;
        this.appliers = new ArrayList<>();
    }

    @SuppressWarnings("unchecked")
    protected B self() {
        return (B) this;
    }

    public B prefix(@Nullable Prefixed prefix) {
        return this.prefix(prefix, true);
    }

    public B withoutPrefix() {
        return this.prefix(null, false);
    }

    private B prefix(@Nullable Prefixed prefix, boolean useCustomPrefix) {
        this.customPrefix = prefix;
        this.useCustomPrefix = useCustomPrefix;
        return this.self();
    }

    public B with(PlaceholderApplier applier) {
        this.appliers.add(applier);
        return this.self();
    }

    public B customize(Consumer<B> consumer) {
        consumer.accept(this.self());
        return this.self();
    }

    public void send(CommandSender target) {
        this.send(Collections.singleton(target));
    }

    public void send(Collection<? extends CommandSender> targets) {
        PlaceholderContext finalContext = this.buildContext();
        MessageDispatchRequest request = new MessageDispatchRequest(
            this.message,
            targets,
            finalContext,
            this.useCustomPrefix,
            this.customPrefix
        );
        this.dispatcher.dispatch(request);
    }

    public void broadcast() {
        List<CommandSender> all = new ArrayList<>(Bukkit.getOnlinePlayers());
        all.add(Bukkit.getConsoleSender());
        this.send(all);
    }

    private PlaceholderContext buildContext() {
        PlaceholderContext.Builder builder = PlaceholderContext.builder();
        this.appliers.forEach(builder::apply);

        return builder.build();
    }
}