package su.nightexpress.engine0.ui.inventory.slot;

import org.jspecify.annotations.NullMarked;

@FunctionalInterface
@NullMarked
public interface SlotProvider {

    int[] getSlots(int size);

}
