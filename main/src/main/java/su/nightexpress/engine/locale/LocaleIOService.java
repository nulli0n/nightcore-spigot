package su.nightexpress.engine.locale;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.util.FileUtil;

@NullMarked
@Deprecated
/**
 * @deprecated This class is deprecated and should not be used in new code.
 */
public class LocaleIOService {

    private static final String DEFAULT_LANGUAGE = "en_us";
    private static final Logger LOGGER           = LoggerFactory.getLogger(LocaleIOService.class);

    private final Path localeDir;

    public LocaleIOService(Path localeDir) {
        this.localeDir = localeDir;
    }

    public Path getLocaleDir() {
        return this.localeDir;
    }

    public void readLocale(LocaleRegistry registry, String language) {
        Path langDir = this.localeDir.resolve(language);

        if (!Files.exists(langDir)) {
            LOGGER.warn("Locale directory for language '{}' does not exist. Falling back to default language '{}'.",
                language, DEFAULT_LANGUAGE
            );
            langDir = this.localeDir.resolve(DEFAULT_LANGUAGE);
        }

        Path finalDir = langDir;

        Map<String, List<LocaleKey<?>>> keysByFile = registry.getRegisteredKeys().stream()
            .collect(Collectors.groupingBy(LocaleKey::getFileName));

        keysByFile.forEach((fileName, fileKeys) -> {
            Path filePath = finalDir.resolve(fileName);
            FileConfig config = this.loadConfigSafely(filePath);
            if (config == null) return;

            fileKeys.forEach(key -> this.applyKey(key, config));

            config.saveChanges();
        });
    }

    private <T> void applyKey(LocaleKey<T> key, FileConfig config) {
        T data = config.getOrSet(key.getPath(), key.getCodec(), key.getDefaultValue());
        key.setValue(data);
    }

    private @Nullable FileConfig loadConfigSafely(Path filePath) {
        try {
            FileUtil.createFile(filePath);
            return FileConfig.load(filePath);
        }
        catch (IOException exception) {
            LOGGER.error("Failed to load or create locale file: " + filePath, exception);
            return null;
        }
    }
}
