package su.nightexpress.engine.permission;

import org.bukkit.permissions.Permissible;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.id.Identifier;

@NullMarked
public interface PermissionResolver {

    PermissionNode resolve(PermissionKey key);

    <S> PermissionNode resolve(PermissionScope<S> scope, S scopeValue, PermissionKey key);

    /**
     * Resolves a permission for the given scope and identifier.
     *
     * @param scope   the permission scope
     * @param scopeId the identifier associated with the scope
     * @param key     the permission key to resolve
     * @return the resolved permission
     */
    PermissionNode resolveById(PermissionScope<?> scope, Identifier scopeId, PermissionKey key);

    /**
     * Checks if the specified permissible target has the permission defined by the given permission key.
     *
     * @param target the permissible target to check
     * @param key    the permission key to check
     * @return true if the target has the permission, false otherwise
     */
    default boolean has(Permissible target, PermissionKey key) {
        return target.hasPermission(this.resolve(key).name());
    }

    /**
     * Checks if the specified permissible target has the permission defined by the given permission scope and key.
     *
     * @param target     the permissible target to check
     * @param scope      the permission scope to check
     * @param scopeValue the value associated with the permission scope
     * @param key        the permission key to check
     * @return true if the target has the permission, false otherwise
     */
    default <S> boolean has(Permissible target, PermissionScope<S> scope, S scopeValue, PermissionKey key) {
        return target.hasPermission(this.resolve(scope, scopeValue, key).name());
    }
}