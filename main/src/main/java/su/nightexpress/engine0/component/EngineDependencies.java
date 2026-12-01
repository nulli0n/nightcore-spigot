package su.nightexpress.engine0.component;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.ui.CoreUIService;
import su.nightexpress.nightcore.NightCorePlugin;
import su.nightexpress.nightcore.userdata.UserDataManager;

@NullMarked
@Deprecated
public interface EngineDependencies {

    NightCorePlugin plugin();

    CoreUIService uiService();

    UserDataManager userService();

    DatabaseClient databaseClient();
}
