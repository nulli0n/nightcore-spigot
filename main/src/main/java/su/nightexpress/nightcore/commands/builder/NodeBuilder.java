package su.nightexpress.nightcore.commands.builder;

import java.util.ArrayList;
import java.util.List;

import org.bukkit.permissions.Permission;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.nightcore.commands.CommandRequirement;
import su.nightexpress.nightcore.commands.tree.CommandNode;

@NullMarked
public abstract class NodeBuilder<T extends NodeBuilder<T>> {

    protected @Nullable String         permission;
    protected List<CommandRequirement> requirements;

    public NodeBuilder() {
        this.requirements = new ArrayList<>();
    }

    protected abstract @NonNull T getThis();

    public abstract CommandNode build();

    public @NonNull T permission(@Nullable Permission permission) {
        return this.permission(permission == null ? null : permission.getName());
    }

    public @NonNull T permission(@Nullable String permission) {
        this.permission = permission;
        return this.getThis();
    }

    public @NonNull T playerOnly() {
        return this.requires(CommandRequirement.playerOnly());
    }

    public @NonNull T requires(@Nullable CommandRequirement requirement) {
        this.requirements.add(requirement);
        return this.getThis();
    }
}
