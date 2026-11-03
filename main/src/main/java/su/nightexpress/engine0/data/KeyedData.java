package su.nightexpress.engine0.data;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.data.key.DataKey;

@NullMarked
public interface KeyedData<D extends DataKey> {

    /**
     * It is important that the implementation returns a cached instance of D,
     * rather than creating a new record each time this method is called.
     */
    D getKey();
}
