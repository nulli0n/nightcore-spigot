package su.nightexpress.nightcore.configuration.codec.core;

import java.math.BigDecimal;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;
import su.nightexpress.nightcore.util.DecimalUtils;

@NullMarked
public final class BigDecimalCodec implements ConfigCodec<BigDecimal> {

    public static final BigDecimalCodec INSTANCE = new BigDecimalCodec();

    @Override
    public BigDecimal read(FileConfig config, String path) {
        String raw = config.getString(path);
        if (raw == null || raw.isBlank()) {
            return BigDecimal.ZERO;
        }

        try {
            BigDecimal parsed = new BigDecimal(raw.trim());
            return DecimalUtils.normalize(parsed);
        }
        catch (NumberFormatException exception) {
            return BigDecimal.ZERO;
        }
    }

    @Override
    public void write(FileConfig config, String path, BigDecimal value) {
        BigDecimal normalized = DecimalUtils.normalize(value);
        config.set(path, normalized.toPlainString());
    }
}