package su.nightexpress.engine0.ui.inventory.settings;

import org.bukkit.inventory.MenuType;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.text.StringReference;
import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.configuration.codec.ConfigCodecs;

@NullMarked
public record StandardMenuSettings(MenuType type,
                                   StringReference title,
                                   int refreshInterval) implements MenuSettings {

    public static StandardMenuSettings of(MenuType type, String title) {
        return new StandardMenuSettings(type, StringReference.of(title), 0);
    }

    public static StandardMenuSettings of(MenuType type, StringReference title) {
        return new StandardMenuSettings(type, title, 0);
    }

    public static StandardMenuSettings load(FileConfig config, MenuSettings defaultSettings) {
        MenuType type = config.getOrSet("settings.menu_type", ConfigCodecs.MENU_TYPE, defaultSettings.type());
        String title = config.getOrSet("settings.title", ConfigCodecs.STRING, defaultSettings.title().get());

        int refreshInterval = config.getOrSet("settings.auto_refresh",
            ConfigCodecs.INT,
            defaultSettings.refreshInterval()
        );

        return new StandardMenuSettings(type, StringReference.of(title), refreshInterval);
    }
}
