package su.nightexpress.engine0.data.cache;

import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.data.KeyedData;
import su.nightexpress.engine0.data.key.DataKey;

@NullMarked
public class FlatExpiringCache<D extends DataKey, V extends KeyedData<D>> extends ExpiringCache<D, V> {

    private final Map<D, CacheEntry<V>> cacheMap = new ConcurrentHashMap<>();

    public FlatExpiringCache(Duration timeToLive) {
        super(timeToLive);
    }

    @Override
    protected void putEntry(D key, CacheEntry<V> entry) {
        this.cacheMap.put(key, entry);
    }

    @Override
    protected Optional<CacheEntry<V>> getEntry(D key) {
        CacheEntry<V> entry = this.cacheMap.get(key);
        if (entry == null) {
            return Optional.empty();
        }

        if (entry.isExpired()) {
            this.cacheMap.remove(key, entry);
            return Optional.empty();
        }

        return Optional.of(entry);
    }

    @Override
    public List<V> getAll() {
        this.cacheMap.values().removeIf(CacheEntry::isExpired);
        return this.cacheMap.values().stream().map(CacheEntry::payload).toList();
    }

    @Override
    public void remove(D key) {
        this.cacheMap.remove(key);
    }

    @Override
    public void clear() {
        this.cacheMap.clear();
    }

    @Override
    public boolean updateIfPresent(V value) {
        D key = value.getKey();
        CacheEntry<V> updated = this.cacheMap.computeIfPresent(key, (k, existing) -> {
            if (existing.isExpired()) {
                return null;
            }
            return existing.withPayload(value);
        });
        return updated != null;
    }
}