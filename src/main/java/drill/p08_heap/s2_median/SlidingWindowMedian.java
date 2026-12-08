package drill.p08_heap.s2_median;

import java.util.*;
import drill.common.*;

/*
 * Sliding Window Median  (Hard)
 * Pattern: Heaps  >  Two heaps
 *
 * Median of every window of size k. You must delete the element that falls out. Lazy
 * deletion on both heaps, and keep the size counters honest after skips.
 *
 * CONTRACT
 * Return the median of every window of length k, left to right (mean of two middles when k
 * is even). Values span the whole int range.
 *
 * Target: O(n log k) time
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
public class SlidingWindowMedian {
    public double[] medianSlidingWindow(int[] nums, int k) {
        throw new UnsupportedOperationException("TODO");
    }
}
