package su.nightexpress.engine0.data.repository;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.data.KeyedData;
import su.nightexpress.engine0.data.key.ScopedDataKey;

@NullMarked
public interface ScopedSQLRepository<P, K, D extends ScopedDataKey<P, K>, V extends KeyedData<D>> extends SQLRepository<D, V> {

    CompletableFuture<List<V>> loadAllByParent(@NonNull P parentId);
}