package su.nightexpress.engine.configuration;

import java.nio.file.Path;
import java.util.List;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.nightcore.config.FileConfig;

@NullMarked
public final class ConfigBootstrapSession implements ConfigConsumer {

    private final ConfigRegistry registry;
    private final ConfigLoader   loader;

    private FileConfig activeFile;

    private boolean modified;
    private boolean frozen;

    public ConfigBootstrapSession(ConfigRegistry registry, ConfigLoader loader, Path filePath) {
        this.registry = registry;
        this.loader = loader;
        this.activeFile = FileConfig.load(filePath);
    }

    @Override
    public void consume(ConfigNamespace namespace) {
        if (this.frozen || this.activeFile == null) {
            throw new IllegalStateException("Config bootstrap session is already closed");
        }

        List<ConfigKey<?>> newKeys = namespace.collectAllKeys();
        this.registry.registerKeys(newKeys);

        ConfigLoader.ReadBatchResult result = this.loader.readKeys(this.activeFile, newKeys);
        if (result.modified()) {
            this.modified = true;
        }
        this.registry.mergeValues(result.values());
    }

    public boolean isFinished() {
        return this.frozen;
    }

    public void finish() {
        if (this.frozen) return;

        if (this.activeFile != null && this.modified) {
            this.loader.save(this.activeFile);
        }

        this.activeFile = null;
        this.modified = false;
        this.frozen = true;
    }
}