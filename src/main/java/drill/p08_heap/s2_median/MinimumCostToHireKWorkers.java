package drill.p08_heap.s2_median;

import java.util.*;
import drill.common.*;

/*
 * Minimum Cost to Hire K Workers  (Hard)
 * Pattern: Heaps  >  Two heaps
 *
 * Pay is proportional to quality, and you pay at least wage[i]. Hire exactly k. Sort by
 * wage/quality ratio. A heap keeps the k smallest qualities in the window of workers you
 * are allowed to underpay at the current ratio.
 *
 * CONTRACT
 * Hire exactly k workers. Each hired worker is paid in proportion to their quality (same
 * rate per unit of quality for the whole group), and at least wage[i]. Return the minimum
 * total pay (within 1e-5).
 *
 * Target: O(n log n) time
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
public class MinimumCostToHireKWorkers {
    public double mincostToHireWorkers(int[] quality, int[] wage, int k) {
        throw new UnsupportedOperationException("TODO");
    }
}
