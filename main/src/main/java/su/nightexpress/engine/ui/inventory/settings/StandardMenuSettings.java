package su.nightexpress.engine.ui.inventory.settings;

import org.bukkit.inventory.MenuType;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.configuration.codec.ConfigCodecs;

@NullMarked
public record StandardMenuSettings(MenuType type,
                                   String title,
                                   int refreshInterval) implements MenuSettings {

    public static StandardMenuSettings of(MenuType type, String title) {
        return new StandardMenuSettings(type, title, 0);
    }

    public static StandardMenuSettings load(FileConfig config, MenuSettings defaultSettings) {
        MenuType type = config.getOrSet("settings.menu_type", ConfigCodecs.MENU_TYPE, defaultSettings.type());
        String title = config.getOrSet("settings.title", ConfigCodecs.STRING, defaultSettings.title());

        int refreshInterval = config.getOrSet("settings.auto_refresh",
            ConfigCodecs.INT,
            defaultSettings.refreshInterval()
        );

        return new StandardMenuSettings(type, title, refreshInterval);
    }
}
