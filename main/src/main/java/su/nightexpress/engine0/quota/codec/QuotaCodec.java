package su.nightexpress.engine0.quota.codec;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.quota.Quota;
import su.nightexpress.engine0.quota.QuotaParams;
import su.nightexpress.engine0.quota.QuotaRanking;
import su.nightexpress.engine0.quota.QuotaValues;
import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;
import su.nightexpress.nightcore.configuration.codec.ConfigCodecs;
import su.nightexpress.nightcore.configuration.exception.CodecReadException;

@NullMarked
public final class QuotaCodec<T extends Comparable<T>> implements ConfigCodec<Quota<T>> {

    private final QuotaValueCodec<T> valueCodec;
    private final QuotaRanking<T>    ranking;

    public QuotaCodec(QuotaValueCodec<T> valueCodec, QuotaRanking<T> ranking) {
        this.valueCodec = Objects.requireNonNull(valueCodec);
        this.ranking = Objects.requireNonNull(ranking);
    }

    @Override
    public Quota<T> read(FileConfig config, String path) throws CodecReadException {
        T fallback = this.valueCodec.read(config, path + ".default_value");

        boolean checkGroups = config.getOrSet(path + ".check_groups", ConfigCodecs.BOOLEAN, true);
        boolean checkPermissions = config.getOrSet(path + ".check_permissions", ConfigCodecs.BOOLEAN, false);
        String permissionPrefix = config.getOrSet(path + ".permission_prefix", ConfigCodecs.STRING, "quota.");

        Map<String, T> entries = new LinkedHashMap<>();
        Set<String> bypasses = config.getOrSet(path + ".bypasses", ConfigCodecs.STRING_SET, Set.of("owner"));

        for (String key : config.getSection(path + ".values")) {
            T limit = this.valueCodec.read(config, path + ".values." + key);
            entries.put(key, limit);
        }

        QuotaParams params = new QuotaParams(checkGroups, checkPermissions, permissionPrefix);
        QuotaValues<T> values = new QuotaValues<>(entries, bypasses);

        return new Quota<>(params, this.ranking, fallback, values);
    }

    @Override
    public void write(FileConfig config, String path, Quota<T> quota) {
        QuotaParams params = quota.getParams();
        QuotaValues<T> values = quota.getValues();

        this.valueCodec.write(config, path + ".default_value", quota.getFallbackValue());

        config.set(path + ".check_groups", ConfigCodecs.BOOLEAN, params.isCheckGroups());
        config.set(path + ".check_permissions", ConfigCodecs.BOOLEAN, params.isCheckPermissions());
        config.set(path + ".permission_prefix", ConfigCodecs.STRING, params.getPermissionPrefix());

        config.remove(path + ".values");
        values.getEntries().forEach((key, limit) -> {
            this.valueCodec.write(config, path + ".values." + key, limit);
        });
        config.set(path + ".bypasses", ConfigCodecs.STRING_SET, values.getBypasses());
    }
}