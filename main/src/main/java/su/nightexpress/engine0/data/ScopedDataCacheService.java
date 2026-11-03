package su.nightexpress.engine0.data;

import java.time.Duration;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.action.ActionResult;
import su.nightexpress.engine0.data.cache.CacheStrategy;
import su.nightexpress.engine0.data.cache.ScopedExpiringCache;
import su.nightexpress.engine0.data.key.ScopedDataKey;
import su.nightexpress.engine0.data.repository.ScopedSQLRepository;

@NullMarked
public abstract class ScopedDataCacheService<P, K, D extends ScopedDataKey<P, K>, V extends KeyedData<D>> extends DataCacheService<D, V> {

    protected final ScopedSQLRepository<P, K, D, V> scopedRepository;
    protected final ScopedExpiringCache<P, K, D, V> scopedCache;

    public ScopedDataCacheService(ScopedSQLRepository<P, K, D, V> repository, Duration cacheTTL) {
        this(repository, new ScopedExpiringCache<>(cacheTTL));
    }

    protected ScopedDataCacheService(ScopedSQLRepository<P, K, D, V> repository,
                                     ScopedExpiringCache<P, K, D, V> cache) {
        super(repository, cache);
        this.scopedRepository = repository;
        this.scopedCache = cache;
    }

    public abstract D createKey(@NonNull P parentId, @NonNull K childKey);

    @Override
    public final V createDefaultData(@NonNull D key) {
        return this.createDefaultData(key.parentId(), key.childKey());
    }

    public abstract V createDefaultData(@NonNull P parentId, @NonNull K childKey);

    public CompletableFuture<List<V>> loadByParentAndCacheAsync(P parentId, CacheStrategy strategy) {
        return this.scopedRepository.loadAllByParent(parentId).whenComplete((list, throwable) -> {
            if (throwable == null && list != null) {
                list.forEach(data -> this.applyCacheStrategy(data, strategy));
            }
        });
    }

    public CompletableFuture<Optional<V>> loadAndCacheAsync(P parentId, K childKey, CacheStrategy strategy) {
        return this.loadAndCacheAsync(this.createKey(parentId, childKey), strategy);
    }

    public CompletableFuture<V> loadOrCreateAndCacheAsync(P parentId, K childKey, CacheStrategy strategy) {
        return this.loadOrCreateAndCacheAsync(this.createKey(parentId, childKey), strategy);
    }

    public CompletableFuture<ActionResult> updateDataAndCreateIfAbsentAsync(P parentId,
                                                                            K childKey,
                                                                            CacheStrategy strategy,
                                                                            Function<V, ActionResult> updater) {
        return this.updateDataAndCreateIfAbsentAsync(this.createKey(parentId, childKey), strategy, updater);
    }

    public CompletableFuture<ActionResult> updateDataIfExistsAsync(P parentId,
                                                                   K childKey,
                                                                   CacheStrategy strategy,
                                                                   Function<V, ActionResult> updater) {
        return this.updateDataIfExistsAsync(this.createKey(parentId, childKey), strategy, updater);
    }

    public Optional<V> getCached(P parentId, K childKey) {
        return this.scopedCache.get(parentId, childKey);
    }

    public List<V> getCachedByParent(P parentId) {
        return this.scopedCache.getAllByParent(parentId);
    }

    public List<V> getCachedByChildKey(K childKey) {
        return this.scopedCache.getAllByChildKey(childKey);
    }

    public V getCachedOrCreate(P parentId, K childKey, CacheStrategy strategy) {
        D key = this.createKey(parentId, childKey);
        return this.getCached(key).orElseGet(() -> {
            V newData = this.createDefaultData(parentId, childKey);
            this.applyCacheStrategy(newData, strategy);
            if (strategy != CacheStrategy.NONE) {
                this.markDirty(newData);
            }
            return newData;
        });
    }

    public V getCachedStrict(P parentId, K childKey) {
        return this.getCached(this.createKey(parentId, childKey))
            .orElseThrow(() -> new IllegalStateException("Data for parent '" + parentId + "' and key '" + childKey +
                "' is not cached!"));
    }

    public void updateCacheStrategy(P parentId, K childKey, CacheStrategy newStrategy) {
        this.updateCacheStrategy(this.createKey(parentId, childKey), newStrategy);
    }

    public void updateCacheStrategyByParent(P parentId, CacheStrategy newStrategy) {
        this.getCachedByParent(parentId).forEach(data -> this.applyCacheStrategy(data, newStrategy));
    }

    public void markDirty(P parentId, K childKey) {
        this.markDirty(this.createKey(parentId, childKey));
    }

    public void markRemoved(P parentId, K childKey) {
        this.markRemoved(this.createKey(parentId, childKey));
    }

    public void markAllRemovedByParent(P parentId) {
        this.scopedCache.getAllByParent(parentId).forEach(this::markRemoved);
    }

    public void markAllRemovedByChildKey(K childKey) {
        this.scopedCache.getAllByChildKey(childKey).forEach(this::markRemoved);
    }
}