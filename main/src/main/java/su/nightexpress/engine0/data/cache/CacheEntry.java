package su.nightexpress.engine0.data.cache;

import java.time.Duration;

import org.jspecify.annotations.NullMarked;

@NullMarked
public record CacheEntry<V>(V payload, long expiresAtEpoch) {

    public static final long PERMANENT_EXPIRATION = -1L;

    public static <V> CacheEntry<V> permanent(V payload) {
        return new CacheEntry<>(payload, PERMANENT_EXPIRATION);
    }

    public static <V> CacheEntry<V> expiringAfter(V payload, Duration ttl) {
        return new CacheEntry<>(payload, System.currentTimeMillis() + ttl.toMillis());
    }

    public CacheEntry<V> withPayload(V newPayload) {
        return new CacheEntry<>(newPayload, this.expiresAtEpoch);
    }

    public boolean isExpired() {
        return this.expiresAtEpoch != PERMANENT_EXPIRATION && System.currentTimeMillis() >= this.expiresAtEpoch;
    }
}