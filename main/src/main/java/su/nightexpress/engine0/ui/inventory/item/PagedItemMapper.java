package su.nightexpress.engine0.ui.inventory.item;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine0.ui.inventory.context.MenuContext;

@NullMarked
@FunctionalInterface
public interface PagedItemMapper<E, T extends MenuContext> {

    /**
     * @param element Current element on the page
     * @param slot    Free inventory slot for this object
     * @return Ready MenuItem or null if the object should be skipped (slot will not shift)
     */
    @Nullable
    MenuItem<T> map(E element, int slot);
}