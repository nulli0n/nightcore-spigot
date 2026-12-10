package su.nightexpress.engine.permission;

import org.bukkit.permissions.Permission;
import org.bukkit.plugin.PluginManager;
import org.jspecify.annotations.NullMarked;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@NullMarked
public final class BukkitPermissionRegistrar implements PermissionRegistrar {

    private static final Logger LOGGER = LoggerFactory.getLogger(BukkitPermissionRegistrar.class);

    private final PluginManager pluginManager;

    public BukkitPermissionRegistrar(PluginManager pluginManager) {
        this.pluginManager = pluginManager;
    }

    @Override
    public boolean register(PermissionNode node) {
        Permission existing = this.pluginManager.getPermission(node.name());
        if (existing != null) {
            if (node.isWildcard()) {
                existing.getChildren().putAll(node.children());
                existing.recalculatePermissibles();
            }
            LOGGER.debug("Permission '{}' already exists in PluginManager; skipping creation.", node.name());
            return false;
        }

        String desc = node.description().isEmpty() ? null : node.description();
        Permission permission = node.isWildcard() ? new Permission(node.name(), desc, node.defaultValue(), node
            .children()) : new Permission(node.name(), desc, node.defaultValue());

        this.pluginManager.addPermission(permission);
        return true;
    }

    @Override
    public void unregister(String permission) {
        this.pluginManager.removePermission(permission);
    }
}