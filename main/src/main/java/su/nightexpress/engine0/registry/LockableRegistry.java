package su.nightexpress.engine0.registry;

import java.util.Collection;
import java.util.List;

import org.jspecify.annotations.NullMarked;

@NullMarked
public interface LockableRegistry<T> extends Iterable<T> {

    boolean requireUnlocked();

    boolean isLocked();

    void lock();

    void register(T entry);

    void registerAll(Collection<T> entries);

    List<T> values();

    void clear();
}
