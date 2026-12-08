package drill.p08_heap.s2_median;

import java.util.*;
import drill.common.*;

/*
 * Minimum Cost to Hire K Workers  (Hard)
 * Pattern: Heaps  >  Two heaps
 *
 * PROBLEM
 * Hire exactly k workers. Each hired worker is paid in proportion to their quality (same
 * rate per unit of quality for the whole group), and at least wage[i]. Return the minimum
 * total pay (within 1e-5).
 *
 * NOTE
 * Pay is proportional to quality, and you pay at least wage[i]. Hire exactly k. Sort by
 * wage/quality ratio. A heap keeps the k smallest qualities in the window of workers you
 * are allowed to underpay at the current ratio.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  quality = {10, 20, 5}, wage = {70, 50, 30}, k = 2
 *     Output: 105.0
 *
 *   Example 2
 *     Input:  quality = {3, 1, 10, 10, 1}, wage = {4, 8, 2, 2, 7}, k = 3
 *     Output: 30.66667
 *
 * CONSTRAINTS
 *   - 1 <= k <= quality.length == wage.length <= 10^4
 *   - 1 <= quality[i], wage[i] <= 10^4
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
