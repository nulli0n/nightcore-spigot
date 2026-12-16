package su.nightexpress.nightcore.util.wrapper;

import org.jspecify.annotations.NonNull;
import su.nightexpress.nightcore.config.ConfigValue;
import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.config.Writeable;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

@Deprecated
public final class UniFormatter implements Writeable {

    // DecimalFormat is not thread safe, so every thread gets its own instance
    private final ThreadLocal<DecimalFormat> formatter;

    private final String       format;
    private final RoundingMode rounding;
    private final Locale       locale;

    private UniFormatter(@NonNull String format, @NonNull RoundingMode rounding, @NonNull Locale locale) {
        this.format = format;
        this.rounding = rounding;
        this.locale = locale;
        this.formatter = ThreadLocal.withInitial(() -> {
            DecimalFormat decimalFormat = new DecimalFormat(format, new DecimalFormatSymbols(locale));
            decimalFormat.setRoundingMode(rounding);
            return decimalFormat;
        });
    }

    @NonNull
    public static UniFormatter of(@NonNull String format, @NonNull RoundingMode rounding) {
        return of(format, rounding, Locale.US);
    }

    @NonNull
    public static UniFormatter of(@NonNull String format, @NonNull RoundingMode rounding, @NonNull Locale locale) {
        return new UniFormatter(format, rounding, locale);
    }

    @NonNull
    public static UniFormatter read(@NonNull FileConfig config, @NonNull String path) {
        String format = ConfigValue.create(path + ".Format", "#,###.##").read(config);
        RoundingMode rounding = ConfigValue.create(path + ".Rounding", RoundingMode.class, RoundingMode.HALF_EVEN).read(
            config);
        String lang = ConfigValue.create(path + ".Locale", Locale.US.toLanguageTag()).read(config);
        Locale locale = Locale.forLanguageTag(lang);

        return of(format, rounding, locale);
    }

    @Override
    public void write(@NonNull FileConfig config, @NonNull String path) {
        config.set(path + ".Format", this.format);
        config.set(path + ".Rounding", this.rounding.name());
        config.set(path + ".Locale", this.locale.toLanguageTag());
    }

    @NonNull
    public String format(double value) {
        return this.formatter.get().format(value);
    }

    @NonNull
    public String getFormat() {
        return this.format;
    }

    @NonNull
    public RoundingMode getRounding() {
        return this.rounding;
    }

    @NonNull
    public Locale getLocale() {
        return this.locale;
    }
}
