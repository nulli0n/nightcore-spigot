package su.nightexpress.engine0.quota;

import org.jspecify.annotations.NullMarked;

@NullMarked
public final class QuotaBuilder<T extends Comparable<T>> {

    private QuotaParams    params;
    private QuotaValues<T> values;
    private T              fallbackValue;

    public QuotaBuilder(T fallbackValue) {
        this.params = QuotaParams.createDefault();
        this.values = QuotaValues.createDefault();
        this.fallbackValue = fallbackValue;
    }

    public QuotaBuilder<T> setParams(QuotaParams.Builder builder) {
        return this.setParams(builder.build());
    }

    public QuotaBuilder<T> setParams(QuotaParams params) {
        this.params = params;
        return this;
    }

    public QuotaBuilder<T> setValues(QuotaValues.Builder<T> builder) {
        return this.setValues(builder.build());
    }

    public QuotaBuilder<T> setValues(QuotaValues<T> values) {
        this.values = values;
        return this;
    }

    public QuotaBuilder<T> setFallbackValue(T fallbackValue) {
        this.fallbackValue = fallbackValue;
        return this;
    }

    public Quota<T> build() {
        return new Quota<>(this.params, QuotaRanking.highest(), this.fallbackValue, this.values);
    }
}
