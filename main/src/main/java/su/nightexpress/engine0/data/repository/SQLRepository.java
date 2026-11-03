package su.nightexpress.engine0.data.repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.data.KeyedData;
import su.nightexpress.engine0.data.key.DataKey;

@NullMarked
public interface SQLRepository<D extends DataKey, V extends KeyedData<D>> {

    CompletableFuture<Optional<V>> loadByKey(@NonNull D key);

    CompletableFuture<List<V>> loadAll();

    CompletableFuture<Void> upsert(Collection<V> data);

    CompletableFuture<Void> delete(Collection<D> keys);
}
