package su.nightexpress.engine0.ui.inventory.slot;

import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

import org.jspecify.annotations.NullMarked;

@NullMarked
public class SlotPattern implements SlotProvider {

    private final TreeMap<Integer, int[]> layouts;

    public SlotPattern() {
        this(new TreeMap<>());
    }

    public SlotPattern(SortedMap<Integer, int[]> layouts) {
        this.layouts = new TreeMap<>(layouts);
    }

    public static SlotPattern of(SortedMap<Integer, int[]> layouts) {
        return new SlotPattern(layouts);
    }

    /**
     * Maps an item amount to a specific array of slots.
     */
    public SlotPattern with(int amount, int... slots) {
        this.layouts.put(amount, slots);
        return this;
    }

    /**
     * Gets the best fitting slot array for the given amount.
     * Uses floorEntry to fallback to the closest smaller layout if an exact match isn't found.
     */
    @Override
    public int[] getSlots(int itemsAmount) {
        if (this.layouts.isEmpty()) return new int[0];

        Map.Entry<Integer, int[]> entry = this.layouts.floorEntry(itemsAmount);
        // If amount is smaller than the smallest defined layout, use the smallest available
        if (entry == null) {
            return this.layouts.firstEntry().getValue();
        }
        return entry.getValue();
    }

    public SortedMap<Integer, int[]> getLayouts() {
        return this.layouts;
    }
}