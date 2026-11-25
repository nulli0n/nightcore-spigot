package su.nightexpress.engine0.quota;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.nightcore.util.LowerCase;

@NullMarked
public class QuotaValues<T extends Comparable<T>> {

    private final Map<String, T> entries;
    private final Set<String>    bypasses;

    public QuotaValues(Map<String, T> entries, Set<String> bypasses) {
        this.bypasses = bypasses.stream()
            .map(LowerCase::internal)
            .collect(Collectors.toUnmodifiableSet());

        Map<String, T> normalized = new LinkedHashMap<>();
        entries.forEach((k, v) -> normalized.put(LowerCase.internal(k), v));
        this.entries = Collections.unmodifiableMap(normalized);
    }

    public static <T extends Comparable<T>> QuotaValues<T> createDefault() {
        Builder<T> builder = builder();
        return builder.build();
    }

    public static <T extends Comparable<T>> Builder<T> builder() {
        return new Builder<>();
    }

    public Map<String, T> getEntries() {
        return this.entries;
    }

    public Set<String> getBypasses() {
        return this.bypasses;
    }

    public static final class Builder<T extends Comparable<T>> {

        private Map<String, T> entries  = Map.of();
        private Set<String>    bypasses = Set.of("owner");

        public Builder<T> setEntries(Map<String, T> entries) {
            this.entries = entries;
            return this;
        }

        public Builder<T> setBypasses(Set<String> bypasses) {
            this.bypasses = bypasses;
            return this;
        }

        public QuotaValues<T> build() {
            return new QuotaValues<>(this.entries, this.bypasses);
        }
    }
}
