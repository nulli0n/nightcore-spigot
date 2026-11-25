package su.nightexpress.engine0.quota;

import org.jspecify.annotations.NullMarked;

@NullMarked
public class QuotaParams {

    private final boolean checkGroups;
    private final boolean checkPermissions;
    private final String  permissionPrefix;

    public QuotaParams(boolean checkGroups, boolean checkPermissions, String permissionPrefix) {
        this.checkGroups = checkGroups;
        this.checkPermissions = checkPermissions;
        this.permissionPrefix = normalizePrefix(permissionPrefix);
    }

    private static String normalizePrefix(String prefix) {
        return prefix.endsWith(".") ? prefix : prefix + ".";
    }

    public static QuotaParams createDefault() {
        return builder().build();
    }

    public static Builder builder() {
        return new Builder();
    }

    public boolean isCheckGroups() {
        return checkGroups;
    }

    public boolean isCheckPermissions() {
        return checkPermissions;
    }

    public String getPermissionPrefix() {
        return permissionPrefix;
    }

    public static final class Builder {

        private boolean checkGroups      = true;
        private boolean checkPermissions;
        private String  permissionPrefix = "your.quota.prefix";

        public Builder setCheckGroups(boolean checkGroups) {
            this.checkGroups = checkGroups;
            return this;
        }

        public Builder setCheckPermissions(boolean checkPermissions) {
            this.checkPermissions = checkPermissions;
            return this;
        }

        public Builder setPermissionPrefix(String permissionPrefix) {
            this.permissionPrefix = permissionPrefix;
            return this;
        }

        public QuotaParams build() {
            return new QuotaParams(this.checkGroups, this.checkPermissions, this.permissionPrefix);
        }
    }
}
