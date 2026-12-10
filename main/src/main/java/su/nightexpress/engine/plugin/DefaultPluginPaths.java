package su.nightexpress.engine.plugin;

import java.nio.file.Path;

import org.jspecify.annotations.NullMarked;

@NullMarked
public record DefaultPluginPaths(Path root, Path config, Path locale, Path menus, Path objects) implements PluginPaths {

    public static DefaultPluginPaths standard(Path dataFolder) {
        return new DefaultPluginPaths(
            dataFolder,
            dataFolder.resolve(CommonFiles.CONFIG_FILE),
            dataFolder.resolve(CommonFiles.DIR_LOCALE),
            dataFolder.resolve(CommonFiles.DIR_MENU),
            dataFolder.resolve(CommonFiles.DIR_OBJECTS)
        );
    }
}