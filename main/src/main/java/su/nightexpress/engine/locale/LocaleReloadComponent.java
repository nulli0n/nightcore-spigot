package su.nightexpress.engine.locale;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.component.BasePluginComponent;

@NullMarked
public class LocaleReloadComponent extends BasePluginComponent {

    private final LocaleReloader reloader;

    public LocaleReloadComponent(LocaleReloader reloader) {
        super();
        this.reloader = reloader;
    }

    @Override
    protected void onReload() {
        this.reloader.reload();
    }

    @Override
    protected void onShutdown() {

    }

    @Override
    protected void onStart() {

    }
}
