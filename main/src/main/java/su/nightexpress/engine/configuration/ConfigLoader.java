package su.nightexpress.engine.configuration;

import java.nio.file.Path;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import org.jspecify.annotations.NullMarked;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.configuration.exception.CodecReadException;

@NullMarked
public class ConfigLoader {

    private static final Logger LOGGER = LoggerFactory.getLogger(ConfigLoader.class);

    public record ReadBatchResult(Map<ConfigKey<?>, Object> values, boolean modified) {
    }

    public FileConfig open(Path filePath) {
        return FileConfig.load(filePath);
    }

    public void save(FileConfig file) {
        file.save();
    }

    public ReadBatchResult readKeys(FileConfig file, Collection<ConfigKey<?>> keys) {
        Map<ConfigKey<?>, Object> resolved = new HashMap<>(keys.size());
        boolean modified = false;

        for (ConfigKey<?> key : keys) {
            ReadOutcome<?> outcome = this.readOrWriteDefault(file, key);
            if (outcome.modified()) {
                modified = true;
            }
            resolved.put(key, outcome.value());
        }

        return new ReadBatchResult(resolved, modified);
    }

    private <T> ReadOutcome<T> readOrWriteDefault(FileConfig file, ConfigKey<T> key) {
        String path = key.fullPath();
        if (!file.contains(path)) {
            file.set(path, key.codec(), key.defaultValue());
            if (key.hasComments()) {
                file.setComments(path, key.comments());
            }
            return new ReadOutcome<>(key.defaultValue(), true);
        }

        try {
            T value = file.read(path, key.codec());
            return new ReadOutcome<>(value, false);
        }
        catch (CodecReadException exception) {
            LOGGER.warn("Failed to read config key '{}', using default value", path, exception);
            return new ReadOutcome<>(key.defaultValue(), false);
        }
    }

    private record ReadOutcome<T>(T value, boolean modified) {
    }
}