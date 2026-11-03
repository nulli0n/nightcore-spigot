package su.nightexpress.engine0.data.key;

import org.jspecify.annotations.NullMarked;

@NullMarked
public interface ScopedDataKey<P, K> extends DataKey {

    P parentId();

    K childKey();
}
