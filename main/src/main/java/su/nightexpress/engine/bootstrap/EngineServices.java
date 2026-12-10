package su.nightexpress.engine.bootstrap;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.component.DatabaseClient;
import su.nightexpress.engine.configuration.ConfigConsumer;
import su.nightexpress.engine.configuration.ConfigReloader;
import su.nightexpress.engine.configuration.ConfigView;
import su.nightexpress.engine.locale.LocaleConsumer;
import su.nightexpress.engine.locale.LocaleReloader;
import su.nightexpress.engine.locale.LocaleView;
import su.nightexpress.engine.permission.PermissionRegistry;
import su.nightexpress.engine.plugin.PluginPaths;
import su.nightexpress.engine.service.ServiceKey;
import su.nightexpress.engine.ui.CoreUIService;
import su.nightexpress.nightcore.userdata.UserDataManager;

@NullMarked
public final class EngineServices {

    public static final ServiceKey<PluginPaths> PATHS = new ServiceKey<>(
        PluginPaths.class, "plugin_paths"
    );

    public static final ServiceKey<ConfigConsumer> CONFIG_CONSUMER = new ServiceKey<>(
        ConfigConsumer.class, "config_consumer"
    );

    public static final ServiceKey<ConfigView> CONFIG_VIEW = new ServiceKey<>(
        ConfigView.class, "config_view"
    );

    public static final ServiceKey<ConfigReloader> CONFIG_RELOADER = new ServiceKey<>(
        ConfigReloader.class, "config_reloader"
    );

    public static final ServiceKey<LocaleView> LOCALE_VIEW = new ServiceKey<>(
        LocaleView.class, "locale_view"
    );

    public static final ServiceKey<LocaleReloader> LOCALE_RELOADER = new ServiceKey<>(
        LocaleReloader.class, "locale_reloader"
    );

    public static final ServiceKey<LocaleConsumer> LOCALE_CONSUMER = new ServiceKey<>(
        LocaleConsumer.class, "locale_consumer"
    );

    public static final ServiceKey<PermissionRegistry> PERMISSIONS = new ServiceKey<>(
        PermissionRegistry.class, "permissions"
    );

    public static final ServiceKey<CoreUIService> UI = new ServiceKey<>(
        CoreUIService.class, "core_ui"
    );

    public static final ServiceKey<UserDataManager> USER_SERVICE = new ServiceKey<>(
        UserDataManager.class, "user_service"
    );

    public static final ServiceKey<DatabaseClient> DATABASE_CLIENT = new ServiceKey<>(
        DatabaseClient.class, "database_client"
    );

    private EngineServices() {
    }
}