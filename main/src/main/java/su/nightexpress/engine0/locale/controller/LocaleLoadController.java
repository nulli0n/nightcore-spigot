package su.nightexpress.engine0.locale.controller;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.component.BasePluginComponent;
import su.nightexpress.engine0.locale.LocaleIOService;
import su.nightexpress.engine0.locale.LocaleRegistry;
import su.nightexpress.engine0.locale.settings.LocaleSettings;
import su.nightexpress.engine0.settings.ReadOnlySettings;
import su.nightexpress.nightcore.NightCorePlugin;

@NullMarked
public class LocaleLoadController extends BasePluginComponent {

    private final NightCorePlugin                  plugin;
    private final LocaleIOService                  ioService;
    private final LocaleRegistry                   registry;
    private final ReadOnlySettings<LocaleSettings> settings;

    public LocaleLoadController(NightCorePlugin plugin,
                                LocaleIOService ioService,
                                LocaleRegistry registry,
                                ReadOnlySettings<LocaleSettings> settings) {
        super();
        this.plugin = plugin;
        this.ioService = ioService;
        this.registry = registry;
        this.settings = settings;
    }

    @Override
    protected void onReload() {
        this.loadLocale();
    }

    @Override
    protected void onShutdown() {
        this.registry.clear();
    }

    @Override
    protected void onStart() {
        this.loadLocale();
    }

    private void loadLocale() {
        String language = this.settings.get().getLanguage();

        this.plugin.extractResources("lang", this.ioService.getLocaleDir());

        this.ioService.readLocale(this.registry, language);
    }
}
