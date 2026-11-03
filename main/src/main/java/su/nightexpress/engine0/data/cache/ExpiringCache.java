package su.nightexpress.engine0.data.cache;

import java.time.Duration;
import java.util.List;
import java.util.Optional;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.data.KeyedData;
import su.nightexpress.engine0.data.key.DataKey;

@NullMarked
public abstract class ExpiringCache<D extends DataKey, V extends KeyedData<D>> {

    protected final Duration timeToLive;

    protected ExpiringCache(Duration timeToLive) {
        this.timeToLive = timeToLive;
    }

    protected CacheEntry<V> createPermanentEntry(V value) {
        return CacheEntry.permanent(value);
    }

    protected CacheEntry<V> createTemporaryEntry(V value) {
        return CacheEntry.expiringAfter(value, this.timeToLive);
    }

    public void putPermanent(V value) {
        this.putEntry(value.getKey(), this.createPermanentEntry(value));
    }

    public void putTemporary(V value) {
        this.putEntry(value.getKey(), this.createTemporaryEntry(value));
    }

    protected abstract void putEntry(D key, CacheEntry<V> entry);

    protected abstract Optional<CacheEntry<V>> getEntry(D key);

    public Optional<V> get(D key) {
        return this.getEntry(key).map(CacheEntry::payload);
    }

    public abstract List<V> getAll();

    public void remove(V data) {
        this.remove(data.getKey());
    }

    public abstract void remove(D key);

    public abstract void clear();

    /**
     * Atomically updates the payload of an existing non-expired cache entry
     * while preserving its expiration timestamp.
     */
    public abstract boolean updateIfPresent(V value);

    public boolean contains(D key) {
        return this.getEntry(key).isPresent();
    }
}