package su.nightexpress.engine0.quota;

import java.util.Objects;

import org.jspecify.annotations.NullMarked;

@NullMarked
public final class Quota<T extends Comparable<T>> {

    private final QuotaParams     params;
    private final QuotaRanking<T> ranking;
    private final T               fallbackValue;
    private final QuotaValues<T>  values;

    public Quota(QuotaParams params,
                 QuotaRanking<T> ranking,
                 T fallbackValue,
                 QuotaValues<T> values) {
        this.params = Objects.requireNonNull(params);
        this.ranking = Objects.requireNonNull(ranking);
        this.fallbackValue = Objects.requireNonNull(fallbackValue);
        this.values = Objects.requireNonNull(values);
    }

    public static <T extends Comparable<T>> QuotaBuilder<T> builder(T fallbackValue) {
        return new QuotaBuilder<>(fallbackValue);
    }

    public QuotaParams getParams() {
        return params;
    }

    public QuotaRanking<T> getRanking() {
        return ranking;
    }

    public T getFallbackValue() {
        return fallbackValue;
    }

    public QuotaValues<T> getValues() {
        return values;
    }
}