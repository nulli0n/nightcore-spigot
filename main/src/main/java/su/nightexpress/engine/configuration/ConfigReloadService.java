package su.nightexpress.engine.configuration;

import java.nio.file.Path;
import java.util.function.BooleanSupplier;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.nightcore.config.FileConfig;

@NullMarked
public final class ConfigReloadService implements ConfigReloader {

    private final Path            filePath;
    private final ConfigRegistry  registry;
    private final ConfigLoader    ioService;
    private final BooleanSupplier bootstrapFinished;

    public ConfigReloadService(Path filePath,
                               ConfigRegistry registry,
                               ConfigLoader ioService,
                               BooleanSupplier bootstrapFinished) {
        this.filePath = filePath;
        this.registry = registry;
        this.ioService = ioService;
        this.bootstrapFinished = bootstrapFinished;
    }

    @Override
    public void reload() {
        if (!this.bootstrapFinished.getAsBoolean()) {
            throw new IllegalStateException("Cannot reload config before bootstrap finishes");
        }

        FileConfig file = this.ioService.open(this.filePath);
        ConfigLoader.ReadBatchResult result = this.ioService.readKeys(file, this.registry.listRegisteredKeys());
        if (result.modified()) {
            this.ioService.save(file);
        }

        this.registry.replaceValues(result.values());
    }
}