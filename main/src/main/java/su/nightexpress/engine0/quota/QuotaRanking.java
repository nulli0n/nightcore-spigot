package su.nightexpress.engine0.quota;

import org.jspecify.annotations.NullMarked;

@FunctionalInterface
@NullMarked
public interface QuotaRanking<T extends Comparable<T>> {

    boolean isBetter(T candidate, T current);

    /* static <T extends Comparable<T>> QuotaRanking<T> highestWithUnlimited() {
        return (candidate, current) -> {
            if (candidate.unlimited()) return !current.unlimited();
            if (current.unlimited()) return false;
    
            return candidate.value().compareTo(current.value()) > 0;
        };
    } */

    static <T extends Comparable<T>> QuotaRanking<T> highest() {
        return (candidate, current) -> candidate.compareTo(current) > 0;
    }

    static <T extends Comparable<T>> QuotaRanking<T> lowest() {
        return (candidate, current) -> candidate.compareTo(current) < 0;
    }
}