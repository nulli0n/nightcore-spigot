package su.nightexpress.engine0.quota.codec;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.quota.QuotaRanking;

@NullMarked
public final class QuotaCodecs {

    public static final QuotaCodec<Integer> LOWEST_INT = new QuotaCodec<>(
        QuotaValueCodecs.INT,
        QuotaRanking.lowest()
    );

    public static final QuotaCodec<Integer> HIGHEST_INT = new QuotaCodec<>(
        QuotaValueCodecs.INT,
        QuotaRanking.highest()
    );

    public static final QuotaCodec<Double> HIGHEST_DECIMAL = new QuotaCodec<>(
        QuotaValueCodecs.DECIMAL,
        QuotaRanking.highest()
    );

    public static final QuotaCodec<Double> LOWEST_DECIMAL = new QuotaCodec<>(
        QuotaValueCodecs.DECIMAL,
        QuotaRanking.lowest()
    );

    private QuotaCodecs() {
    }
}
