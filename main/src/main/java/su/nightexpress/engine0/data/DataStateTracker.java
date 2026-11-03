package su.nightexpress.engine0.data;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine0.data.key.DataKey;

@NullMarked
public class DataStateTracker<D extends DataKey> {

    private final Map<D, State> stateMap = new ConcurrentHashMap<>();

    public enum State {
        DIRTY,
        REMOVED
    }

    public record Snapshot<D>(Set<D> dirtyKeys, Set<D> removedKeys) {
    }

    public void markDirty(D key) {
        this.stateMap.put(key, State.DIRTY);
    }

    public void markRemoved(D key) {
        this.stateMap.put(key, State.REMOVED);
    }

    public void clearState(D key) {
        this.stateMap.remove(key);
    }

    public Snapshot<D> flush() {
        Set<D> dirty = new HashSet<>();
        Set<D> removed = new HashSet<>();

        this.stateMap.forEach((key, state) -> {
            if (this.stateMap.remove(key, state)) {
                if (state == State.DIRTY) {
                    dirty.add(key);
                }
                else if (state == State.REMOVED) {
                    removed.add(key);
                }
            }
        });

        return new Snapshot<>(dirty, removed);
    }
}