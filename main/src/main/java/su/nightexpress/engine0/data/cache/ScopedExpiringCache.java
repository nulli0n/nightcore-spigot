package su.nightexpress.engine0.data.cache;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.data.KeyedData;
import su.nightexpress.engine0.data.key.ScopedDataKey;

@NullMarked
public class ScopedExpiringCache<P, K, D extends ScopedDataKey<P, K>, V extends KeyedData<D>> extends ExpiringCache<D, V> {

    private final Map<P, Map<K, CacheEntry<V>>> cacheMap = new ConcurrentHashMap<>();

    public ScopedExpiringCache(Duration timeToLive) {
        super(timeToLive);
    }

    @Override
    protected void putEntry(D key, CacheEntry<V> entry) {
        this.putEntry(key.parentId(), key.childKey(), entry);
    }

    protected void putEntry(P parentId, K childKey, CacheEntry<V> entry) {
        this.cacheMap.compute(parentId, (p, parentMap) -> {
            Map<K, CacheEntry<V>> target = (parentMap != null) ? parentMap : new ConcurrentHashMap<>();
            target.put(childKey, entry);
            return target;
        });
    }

    @Override
    protected Optional<CacheEntry<V>> getEntry(D key) {
        return this.getEntry(key.parentId(), key.childKey());
    }

    protected Optional<CacheEntry<V>> getEntry(P parentId, K childKey) {
        Map<K, CacheEntry<V>> parentMap = this.cacheMap.get(parentId);
        if (parentMap == null) {
            return Optional.empty();
        }

        CacheEntry<V> entry = parentMap.get(childKey);
        if (entry == null) {
            return Optional.empty();
        }

        if (entry.isExpired()) {
            parentMap.remove(childKey, entry);
            this.cleanUpParentIfEmpty(parentId, parentMap);
            return Optional.empty();
        }

        return Optional.of(entry);
    }

    public Optional<V> get(P parentId, K childKey) {
        return this.getEntry(parentId, childKey).map(CacheEntry::payload);
    }

    public boolean contains(P parentId, K childKey) {
        return this.getEntry(parentId, childKey).isPresent();
    }

    @Override
    public List<V> getAll() {
        List<V> result = new ArrayList<>();
        for (P parentId : this.cacheMap.keySet()) {
            result.addAll(this.getAllByParent(parentId));
        }
        return result;
    }

    public List<V> getAllByParent(P parentId) {
        Map<K, CacheEntry<V>> parentMap = this.cacheMap.get(parentId);
        if (parentMap == null) {
            return List.of();
        }

        parentMap.values().removeIf(CacheEntry::isExpired);
        this.cleanUpParentIfEmpty(parentId, parentMap);

        return parentMap.values().stream().map(CacheEntry::payload).toList();
    }

    public List<V> getAllByChildKey(K childKey) {
        List<V> list = new ArrayList<>();

        for (P parentId : this.cacheMap.keySet()) {
            this.get(parentId, childKey).ifPresent(list::add);
        }

        return list;
    }

    @Override
    public void remove(D key) {
        this.remove(key.parentId(), key.childKey());
    }

    public void remove(P parentId, K childKey) {
        Map<K, CacheEntry<V>> parentMap = this.cacheMap.get(parentId);
        if (parentMap != null) {
            parentMap.remove(childKey);
            this.cleanUpParentIfEmpty(parentId, parentMap);
        }
    }

    public void removeAllForParent(P parentId) {
        this.cacheMap.remove(parentId);
    }

    @Override
    public void clear() {
        this.cacheMap.clear();
    }

    @Override
    public boolean updateIfPresent(V value) {
        D key = value.getKey();
        P parentId = key.parentId();
        K childKey = key.childKey();

        Map<K, CacheEntry<V>> parentMap = this.cacheMap.get(parentId);
        if (parentMap == null) {
            return false;
        }

        CacheEntry<V> updated = parentMap.computeIfPresent(childKey, (k, existing) -> {
            if (existing.isExpired()) {
                return null;
            }
            return existing.withPayload(value);
        });

        if (updated == null) {
            this.cleanUpParentIfEmpty(parentId, parentMap);
            return false;
        }

        return true;
    }

    private void cleanUpParentIfEmpty(P parentId, Map<K, CacheEntry<V>> parentMap) {
        if (parentMap.isEmpty()) {
            this.cacheMap.computeIfPresent(parentId, (p, currentMap) -> currentMap.isEmpty() ? null : currentMap);
        }
    }
}