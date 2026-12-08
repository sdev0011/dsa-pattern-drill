package drill.p08_heap.s2_median;

import java.util.*;
import drill.common.*;

/*
 * Sliding Window Median  (Hard)
 * Pattern: Heaps  >  Two heaps
 *
 * PROBLEM
 * Return the median of every window of length k, left to right (mean of two middles when k
 * is even). Values span the whole int range.
 *
 * NOTE
 * Median of every window of size k. You must delete the element that falls out. Lazy
 * deletion on both heaps, and keep the size counters honest after skips.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {1, 3, -1, -3, 5, 3, 6, 7}, k = 3
 *     Output: {1, -1, -1, 3, 5, 6}
 *
 *   Example 2
 *     Input:  nums = {1, 2, 3, 4, 2, 3, 1, 4, 2}, k = 3
 *     Output: {2, 3, 3, 3, 2, 3, 2}
 *
 * CONSTRAINTS
 *   - 1 <= k <= nums.length <= 10^5
 *   - -2^31 <= nums[i] <= 2^31 - 1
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
