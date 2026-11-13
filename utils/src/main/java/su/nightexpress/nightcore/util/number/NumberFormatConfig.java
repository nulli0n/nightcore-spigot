package su.nightexpress.nightcore.util.number;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

import org.jspecify.annotations.NullMarked;

@NullMarked
public record NumberFormatConfig(String pattern,
                                 char decimalSeparator,
                                 char groupingSeparator,
                                 RoundingMode roundingMode) {

    public static final NumberFormatConfig DEFAULT = new NumberFormatConfig(
        "#,##0.##",
        '.',
        ',',
        RoundingMode.FLOOR
    );

    /**
     * Creates a DecimalFormatSymbols instance with Locale.ROOT as the base locale, setting the decimal and grouping
     * separators according to the configuration.
     */
    public DecimalFormatSymbols toSymbols() {
        DecimalFormatSymbols symbols = DecimalFormatSymbols.getInstance(Locale.ROOT);
        symbols.setDecimalSeparator(this.decimalSeparator);
        symbols.setGroupingSeparator(this.groupingSeparator);
        return symbols;
    }

    /**
     * Creates a DecimalFormat instance using the current configuration, including pattern, symbols, and rounding mode.
     */
    public DecimalFormat createDecimalFormat() {
        DecimalFormat format = new DecimalFormat(this.pattern, this.toSymbols());
        format.setRoundingMode(this.roundingMode);
        return format;
    }
}