package su.nightexpress.nightcore.commands.builder;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine0.locale.LocaleKey;
import su.nightexpress.engine0.locale.type.LocalizedLabel;
import su.nightexpress.engine0.text.StringReference;
import su.nightexpress.nightcore.commands.NodeExecutor;
import su.nightexpress.nightcore.commands.tree.ExecutableNode;
import su.nightexpress.nightcore.locale.entry.TextLocale;

@NullMarked
public abstract class ExecutableNodeBuilder<N extends ExecutableNode, B extends ExecutableNodeBuilder<N, B>> extends NodeBuilder<B> {

    protected final String name;

    protected StringReference        description;
    protected @Nullable NodeExecutor executor;

    protected ExecutableNodeBuilder(String name) {
        super();
        this.name = name;
        this.description = () -> "";
    }

    @Override
    protected abstract @NonNull B getThis();

    public abstract @NonNull N build();

    public @NonNull B description(TextLocale locale) {
        return this.description(locale.text());
    }

    public @NonNull B description(LocaleKey<LocalizedLabel> key) {
        return this.description(key.get());
    }

    public @NonNull B description(StringReference ref) {
        this.description = ref;
        return this.getThis();
    }

    public @NonNull B description(String description) {
        return this.description(StringReference.of(description));
    }

    public @NonNull B executes(@Nullable NodeExecutor executor) {
        this.executor = executor;
        return this.getThis();
    }

    public @Nullable NodeExecutor getExecutor() {
        return this.executor;
    }

    public String getName() {
        return this.name;
    }
}
