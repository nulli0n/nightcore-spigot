package su.nightexpress.engine0.data;

import java.time.Duration;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.action.ActionResult;
import su.nightexpress.engine0.data.cache.CacheStrategy;
import su.nightexpress.engine0.data.cache.ExpiringCache;
import su.nightexpress.engine0.data.cache.FlatExpiringCache;
import su.nightexpress.engine0.data.key.DataKey;
import su.nightexpress.engine0.data.repository.SQLRepository;

@NullMarked
public abstract class DataCacheService<D extends DataKey, V extends KeyedData<D>> {

    protected final SQLRepository<D, V> repository;
    protected final ExpiringCache<D, V> cache;
    protected final DataStateTracker<D> stateTracker;

    public DataCacheService(SQLRepository<D, V> repository, Duration cacheTTL) {
        this(repository, new FlatExpiringCache<>(cacheTTL));
    }

    protected DataCacheService(SQLRepository<D, V> repository, ExpiringCache<D, V> cache) {
        this.repository = repository;
        this.cache = cache;
        this.stateTracker = new DataStateTracker<>();
    }

    protected void applyCacheStrategy(V data, CacheStrategy strategy) {
        switch (strategy) {
            case PERMANENT -> this.cache.putPermanent(data);
            case TEMPORARY -> this.cache.putTemporary(data);
            case NONE -> this.cache.remove(data.getKey());
        }
    }

    public abstract V createDefaultData(@NonNull D key);

    public CompletableFuture<Optional<V>> loadAndCacheAsync(D key, CacheStrategy strategy) {
        Optional<V> cached = this.cache.get(key);
        if (cached.isPresent()) {
            return CompletableFuture.completedFuture(cached);
        }

        return this.repository.loadByKey(key).whenComplete((optionalData, throwable) -> {
            if (throwable == null && optionalData != null) {
                optionalData.ifPresent(data -> this.applyCacheStrategy(data, strategy));
            }
        });
    }

    public CompletableFuture<V> loadOrCreateAndCacheAsync(D key, CacheStrategy strategy) {
        return this.loadAndCacheAsync(key, strategy).thenApply(optionalData -> {
            if (optionalData.isPresent()) {
                return optionalData.get();
            }

            V newData = this.createDefaultData(key);
            this.applyCacheStrategy(newData, strategy);

            if (strategy != CacheStrategy.NONE) {
                this.markDirty(newData);
            }

            return newData;
        });
    }

    public CompletableFuture<ActionResult> updateDataAndCreateIfAbsentAsync(D key,
                                                                            CacheStrategy strategy,
                                                                            Function<V, ActionResult> updater) {
        return this.loadOrCreateAndCacheAsync(key, strategy).thenApply(data -> {
            ActionResult result = updater.apply(data);
            if (result.success()) {
                this.markDirty(data);
            }
            return result;
        });
    }

    public CompletableFuture<ActionResult> updateDataIfExistsAsync(D key,
                                                                   CacheStrategy strategy,
                                                                   Function<V, ActionResult> updater) {
        return this.loadAndCacheAsync(key, strategy).thenApply(optional -> {
            if (optional.isPresent()) {
                V data = optional.get();
                ActionResult result = updater.apply(data);
                if (result.success()) {
                    this.markDirty(data);
                }
                return result;
            }
            return ActionResult.fail();
        });
    }

    public Optional<V> getCached(D key) {
        return this.cache.get(key);
    }

    public V getCachedOrCreate(D key, CacheStrategy strategy) {
        return this.getCached(key).orElseGet(() -> {
            V newData = this.createDefaultData(key);
            this.applyCacheStrategy(newData, strategy);
            if (strategy != CacheStrategy.NONE) {
                this.markDirty(newData);
            }
            return newData;
        });
    }

    public V getCachedStrict(D key) {
        return this.getCached(key)
            .orElseThrow(() -> new IllegalStateException("Data for key '" + key + "' is not cached!"));
    }

    public void ingestSyncData(V data) {
        this.cache.updateIfPresent(data);
        this.stateTracker.clearState(data.getKey());
    }

    public void updateCacheStrategy(D key, CacheStrategy newStrategy) {
        this.getCached(key).ifPresent(data -> this.applyCacheStrategy(data, newStrategy));
    }

    public void updateCacheStrategy(V data, CacheStrategy newStrategy) {
        this.applyCacheStrategy(data, newStrategy);
    }

    public void clearCache() {
        this.cache.clear();
    }

    public void markDirty(V data) {
        this.markDirty(data.getKey());
    }

    public void markDirty(D key) {
        this.stateTracker.markDirty(key);
    }

    public void markRemoved(V data) {
        this.markRemoved(data.getKey());
    }

    public void markRemoved(D key) {
        this.stateTracker.markRemoved(key);
        this.cache.remove(key);
    }

    public CompletableFuture<Void> saveDirtyData() {
        DataStateTracker.Snapshot<D> snapshot = this.stateTracker.flush();

        Set<V> toSave = new HashSet<>();
        for (D key : snapshot.dirtyKeys()) {
            this.cache.get(key).ifPresent(toSave::add);
        }

        Set<D> toRemove = snapshot.removedKeys();

        CompletableFuture<Void> saveFuture = toSave.isEmpty() ? CompletableFuture.completedFuture(
            null) : this.repository.upsert(toSave);

        CompletableFuture<Void> deleteFuture = toRemove.isEmpty() ? CompletableFuture.completedFuture(
            null) : this.repository.delete(toRemove);

        return CompletableFuture.allOf(saveFuture, deleteFuture);
    }
}