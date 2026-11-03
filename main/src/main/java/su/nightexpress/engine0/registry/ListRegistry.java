package su.nightexpress.engine0.registry;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.function.Supplier;

import org.jspecify.annotations.NullMarked;

@NullMarked
public class ListRegistry<T> implements LockableRegistry<T> {

    private final List<T> entries;

    private boolean locked;

    public ListRegistry() {
        this(ArrayList::new);
    }

    public ListRegistry(Supplier<? extends List<T>> supplier) {
        this.entries = supplier.get();
    }

    @Override
    public Iterator<T> iterator() {
        return this.entries.iterator();
    }

    @Override
    public boolean requireUnlocked() {
        if (this.locked) {
            throw new IllegalStateException("Registry is locked, operation not allowed.");
        }
        return true;
    }

    @Override
    public boolean isLocked() {
        return this.locked;
    }

    @Override
    public void lock() {
        this.locked = true;
    }

    @Override
    public void register(T entry) {
        this.requireUnlocked();
        this.entries.add(entry);
    }

    @Override
    public void registerAll(Collection<T> entries) {
        this.requireUnlocked();
        this.entries.addAll(entries);
    }

    @Override
    public List<T> values() {
        return Collections.unmodifiableList(this.entries);
    }

    @Override
    public void clear() {
        this.requireUnlocked();
        this.entries.clear();
    }
}
