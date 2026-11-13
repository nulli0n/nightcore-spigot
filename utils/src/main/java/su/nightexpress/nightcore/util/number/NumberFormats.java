package su.nightexpress.nightcore.util.number;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.concurrent.atomic.AtomicReference;

public final class NumberFormats {

    private static final AtomicReference<NumberFormatStrategy> DEFAULT_STRATEGY = new AtomicReference<>(
        createStrategy(NumberFormatConfig.DEFAULT)
    );

    private NumberFormats() {
    }

    /**
     * Called once during the initial load or when the plugin configuration is reloaded.
     * This updates the global default number format strategy based on the new configuration.
     */
    public static void configureDefault(NumberFormatConfig config) {
        DEFAULT_STRATEGY.set(createStrategy(config));
    }

    /**
     * Returns the current global number format strategy.
     */
    public static NumberFormatStrategy getDefaultStrategy() {
        return DEFAULT_STRATEGY.get();
    }

    /**
     * Creates a thread-safe number format strategy based on the explicit configuration parameters (without relying on
     * Locale).
     */
    public static NumberFormatStrategy createStrategy(NumberFormatConfig config) {
        ThreadLocal<DecimalFormat> threadLocalFormat = ThreadLocal.withInitial(config::createDecimalFormat);

        return value -> {
            BigDecimal normalized = value.compareTo(BigDecimal.ZERO) == 0 ? BigDecimal.ZERO : value;
            return threadLocalFormat.get().format(normalized);
        };
    }

    /**
     * Formats the given BigDecimal value using the default global number format strategy.
     * This is a convenient static method that leverages the globally configured formatting rules.
     */
    public static String formatUserFriendly(BigDecimal value) {
        return DEFAULT_STRATEGY.get().format(value);
    }

    public static String formatUserFriendly(BigDecimal value, NumberFormatStrategy customStrategy) {
        return customStrategy.format(value);
    }

    /**
     * Raw representation of the number without any formatting, suitable for parsing and serialization.
     */
    public static String toCleanPlainString(BigDecimal value) {
        if (value.compareTo(BigDecimal.ZERO) == 0) {
            return "0";
        }
        return value.stripTrailingZeros().toPlainString();
    }
}