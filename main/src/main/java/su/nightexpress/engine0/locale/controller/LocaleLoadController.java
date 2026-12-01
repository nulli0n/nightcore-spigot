package su.nightexpress.engine0.locale.controller;

import java.util.function.Supplier;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.component.BasePluginComponent;
import su.nightexpress.engine0.locale.LocaleIOService;
import su.nightexpress.engine0.locale.LocaleRegistry;
import su.nightexpress.nightcore.NightCorePlugin;

@NullMarked
public class LocaleLoadController extends BasePluginComponent {

    private final NightCorePlugin  plugin;
    private final LocaleIOService  ioService;
    private final LocaleRegistry   registry;
    private final Supplier<String> localeSetting;

    public LocaleLoadController(NightCorePlugin plugin,
                                LocaleIOService ioService,
                                LocaleRegistry registry,
                                Supplier<String> localeSetting) {
        super();
        this.plugin = plugin;
        this.ioService = ioService;
        this.registry = registry;
        this.localeSetting = localeSetting;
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
        String language = this.localeSetting.get();

        this.plugin.extractResources("lang", this.ioService.getLocaleDir());

        this.ioService.readLocale(this.registry, language);
    }
}
