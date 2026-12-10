package su.nightexpress.engine.permission;

import java.util.Map;

import org.bukkit.permissions.PermissionDefault;
import org.jspecify.annotations.NullMarked;

@NullMarked
public record PermissionNode(String name,
                             PermissionDefault defaultValue,
                             String description,
                             Map<String, Boolean> children) {

    public PermissionNode {
        children = Map.copyOf(children);
    }

    public static PermissionNode leaf(String name, PermissionDefault defaultValue, String description) {
        return new PermissionNode(name, defaultValue, description, Map.of());
    }

    public static PermissionNode wildcard(String name, Map<String, Boolean> children) {
        return new PermissionNode(name, PermissionDefault.OP, "", children);
    }

    public boolean isWildcard() {
        return !this.children.isEmpty();
    }
}