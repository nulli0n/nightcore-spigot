package su.nightexpress.engine0.quota;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.NullMarked;

@NullMarked
public record QuotaLimit<T extends Comparable<T>>(@NonNull T value, boolean isBypass) {

    public static <T extends Comparable<T>> QuotaLimit<T> bypass(@NonNull T value) {
        return new QuotaLimit<>(value, true);
    }

    public static <T extends Comparable<T>> QuotaLimit<T> of(@NonNull T value) {
        return new QuotaLimit<>(value, false);
    }

    public boolean isWithinLimit(T currentAmount) {
        return isBypass || currentAmount.compareTo(value) < 0;
    }

    public boolean isReachedBy(T currentAmount) {
        return !isBypass && currentAmount.compareTo(value) >= 0;
    }
}
