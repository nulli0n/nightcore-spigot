package su.nightexpress.nightcore.util;

import java.math.BigDecimal;

import org.jspecify.annotations.NullMarked;

@NullMarked
public final class DecimalUtils {

    private DecimalUtils() {
    }

    public static boolean isNonNegative(BigDecimal value) {
        return value.signum() >= 0;
    }

    public static boolean isZeroOrNegative(BigDecimal value) {
        return value.signum() <= 0;
    }

    /**
     * Clamps the given BigDecimal value to be non-negative.
     * If the value is less than or equal to zero, it returns BigDecimal.ZERO.
     *
     * @param value the BigDecimal value to clamp
     * @return the clamped BigDecimal value
     */
    public static BigDecimal clampNonNegative(BigDecimal value) {
        return value.signum() <= 0 ? BigDecimal.ZERO : value;
    }

    /**
     * Normalizes the given BigDecimal value by stripping trailing zeros and ensuring non-negative values.
     * If the value is less than or equal to zero, it returns BigDecimal.ZERO.
     *
     * @param value the BigDecimal value to normalize
     * @return the normalized BigDecimal value
     */
    public static BigDecimal normalize(BigDecimal value) {
        if (value.signum() == 0) {
            return BigDecimal.ZERO;
        }

        BigDecimal stripped = value.stripTrailingZeros();
        return stripped.signum() == 0 ? BigDecimal.ZERO : stripped;
    }
}