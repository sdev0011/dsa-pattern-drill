package drill.p08_heap.s2_median;

import java.util.*;
import drill.common.*;

/*
 * Minimum Cost to Hire K Workers  (Hard)
 * Pattern: Heaps  >  Two heaps
 *
 * PROBLEM
 * There are n workers; worker i has quality[i] and expects at least wage[i]. Hire exactly k
 * of them. In the hired group, everyone must be paid at the same rate per unit of quality,
 * and each person must get at least their expected wage.
 *
 * Return the least total amount of money needed. Answers within 1e-5 are accepted.
 *
 * HINT
 * Pay is proportional to quality, and you pay at least wage[i]. Hire exactly k. Sort by
 * wage/quality ratio. A heap keeps the k smallest qualities in the window of workers you
 * are allowed to underpay at the current ratio.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  quality = {10, 20, 5}, wage = {70, 50, 30}, k = 2
 *     Output: 105.0
 *     Explanation: Hire workers 0 and 2. Worker 0 needs 7 per unit of quality, so pay
 *     70 to worker 0 and 35 to worker 2: 105 in total.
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
