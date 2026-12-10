package su.nightexpress.engine.permission;

import org.bukkit.permissions.PermissionDefault;
import org.jspecify.annotations.NullMarked;

@NullMarked
public final class PermissionKey {

    private final String            relativePath;
    private final PermissionDefault defaultValue;
    private final String            description;

    /**
     * Constructs a new PermissionKey with the specified relative path, default value, and description.
     *
     * @param relativePath the relative path of the permission node
     * @param defaultValue the default value of the permission node
     * @param description  the description of the permission node
     */
    PermissionKey(String relativePath, PermissionDefault defaultValue, String description) {
        this.relativePath = relativePath;
        this.defaultValue = defaultValue;
        this.description = description;
    }

    public String relativePath() {
        return this.relativePath;
    }

    public PermissionDefault defaultValue() {
        return this.defaultValue;
    }

    public String description() {
        return this.description;
    }

    @Override
    public String toString() {
        return "PermissionKey[" + this.relativePath + "]";
    }
}