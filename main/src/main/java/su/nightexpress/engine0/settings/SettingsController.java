package su.nightexpress.engine0.settings;

import java.nio.file.Path;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.component.PluginComponent;
import su.nightexpress.nightcore.config.FileConfig;

@NullMarked
public class SettingsController<T> implements PluginComponent {

    private final Path                path;
    private final SettingsLoader<T>   loader;
    private final SettingsProvider<T> provider;
    private final boolean             instaLoad;

    public SettingsController(Path path, SettingsLoader<T> loader, SettingsProvider<T> provider, boolean instaLoad) {
        this.path = path;
        this.loader = loader;
        this.provider = provider;
        this.instaLoad = instaLoad;

        if (instaLoad) {
            this.loadSettings();
        }
    }

    public static <T> SettingsController<T> createInstant(Path path,
                                                          SettingsLoader<T> loader,
                                                          SettingsProvider<T> provider) {
        return new SettingsController<>(path, loader, provider, true);
    }

    public static <T> SettingsController<T> createLazy(Path path,
                                                       SettingsLoader<T> loader,
                                                       SettingsProvider<T> provider) {
        return new SettingsController<>(path, loader, provider, false);
    }

    public final void loadSettings() {
        FileConfig.load(this.path).edit(config -> {
            T newSettings = this.loader.loadFrom(config);
            this.provider.update(newSettings);
        });
    }

    @Override
    public void reload() {
        this.loadSettings();
    }

    @Override
    public void shutdown() {

    }

    @Override
    public void start() {
        if (!this.instaLoad) {
            this.loadSettings();
        }
    }

    @Override
    public boolean isRunning() {
        return true;
    }
}