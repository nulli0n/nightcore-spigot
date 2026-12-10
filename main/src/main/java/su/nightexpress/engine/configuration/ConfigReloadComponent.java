package su.nightexpress.engine.configuration;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.component.BasePluginComponent;

@NullMarked
public class ConfigReloadComponent extends BasePluginComponent {

    private final ConfigReloader reloader;

    public ConfigReloadComponent(ConfigReloader reloader) {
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
