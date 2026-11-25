package su.nightexpress.engine0.quota.codec;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.configuration.codec.ConfigCodecs;

@NullMarked
public final class QuotaValueCodecs {

    public static final QuotaValueCodec<Integer> INT = integer();
    //public static final QuotaValueCodec<Integer> INT_UNLIMITED = integer(true);

    public static final QuotaValueCodec<Double> DECIMAL = decimal();
    //public static final QuotaValueCodec<Double> DECIMAL_UNLIMITED = decimal(true);

    static QuotaValueCodec<Integer> integer() {
        return new QuotaValueCodec<>() {

            @Override
            public Integer read(FileConfig config, String path) {
                return config.getOrSet(path, ConfigCodecs.INT, 0);
            }

            @Override
            public void write(FileConfig config, String path, Integer value) {
                config.set(path, ConfigCodecs.INT, value);
            }
        };
    }

    static QuotaValueCodec<Double> decimal() {
        return new QuotaValueCodec<>() {

            @Override
            public Double read(FileConfig config, String path) {
                return config.getOrSet(path, ConfigCodecs.DOUBLE, 0.0);
            }

            @Override
            public void write(FileConfig config, String path, Double value) {
                config.set(path, ConfigCodecs.DOUBLE, value);
            }
        };
    }

    private QuotaValueCodecs() {
    }
}
