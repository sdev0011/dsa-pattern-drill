package drill.p08_heap.s2_median;

import java.util.*;
import drill.common.*;

/*
 * Find Median from Data Stream  (Hard)
 * Pattern: Heaps  >  Two heaps
 *
 * addNum and findMedian. The two-heap invariant above. Do not sort on each query.
 *
 * CONTRACT
 * addNum(x) adds a value. findMedian() returns the median of everything added so far (the
 * mean of the two middle values for an even count). Values span the whole int range.
 *
 * Target: O(log n) add, O(1) median
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * The window slides and you must delete an arbitrary value, not the top. Lazy-delete: a map
 * of pending removals, and pop a top only when it is pending.
 *   Which line of your code breaks?
 */
public class FindMedianFromDataStream {
    public void addNum(int x) {
        throw new UnsupportedOperationException("TODO");
    }
    public double findMedian() {
        throw new UnsupportedOperationException("TODO");
    }
}
