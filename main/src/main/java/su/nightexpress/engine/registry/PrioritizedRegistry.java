package su.nightexpress.engine.registry;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Predicate;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

@NullMarked
public final class PrioritizedRegistry<H> {

    private final List<Entry<H>> entries = new CopyOnWriteArrayList<>();

    private record Entry<H>(int priority, @NonNull H handler) implements Comparable<Entry<H>> {

        @Override
        public int compareTo(@Nullable Entry<H> other) {
            if (other == null) {
                return -1; // Null entries are considered lower priority
            }
            return Integer.compare(other.priority, this.priority);
        }
    }

    public void clear() {
        this.entries.clear();
    }

    public boolean isEmpty() {
        return this.entries.isEmpty();
    }

    public void register(int priority, @NonNull H handler) {
        this.entries.add(new Entry<>(priority, handler));
        this.entries.sort(null); // Sort entries by priority after adding a new one

    }

    public @NonNull H resolve(Predicate<H> matcher) {
        return this.resolveOptional(matcher)
            .orElseThrow(() -> new IllegalStateException(
                "No matching handler found and no default fallback registered!"));
    }

    public Optional<H> resolveOptional(Predicate<H> matcher) {
        for (Entry<H> entry : this.entries) {
            if (matcher.test(entry.handler())) {
                return Optional.of(entry.handler());
            }
        }
        return Optional.empty();
    }

    public @NonNull H getFirst() {
        if (this.entries.isEmpty()) {
            throw new IllegalStateException("No handlers registered!");
        }
        return this.entries.getFirst().handler();
    }

    public List<H> list() {
        List<H> handlers = new CopyOnWriteArrayList<>();
        for (Entry<H> entry : this.entries) {
            handlers.add(entry.handler());
        }

        return handlers;
    }
}