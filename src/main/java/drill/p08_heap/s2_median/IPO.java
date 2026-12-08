package drill.p08_heap.s2_median;

import java.util.*;
import drill.common.*;

/*
 * IPO  (Hard)
 * Pattern: Heaps  >  Two heaps
 *
 * PROBLEM
 * You start with capital w and may finish at most k distinct projects, one after another.
 * Project i needs capital[i] to start and adds profits[i] to your capital when done. Return
 * the final capital.
 *
 * NOTE
 * k distinct projects. You gain profit as capital. At each step you may only start a
 * project whose capital requirement you already meet. Maximize final capital.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  k = 2, w = 0, profits = {1, 2, 3}, capital = {0, 1, 1}
 *     Output: 4
 *
 *   Example 2
 *     Input:  k = 3, w = 0, profits = {1, 2, 3}, capital = {0, 1, 2}
 *     Output: 6
 *
 * CONSTRAINTS
 *   - 1 <= k <= 10^5
 *   - 0 <= w <= 10^9
 *   - 1 <= profits.length == capital.length <= 10^5
 *   - 0 <= profits[i] <= 10^4
 *   - 0 <= capital[i] <= 10^9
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
public class IPO {
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        throw new UnsupportedOperationException("TODO");
    }
}
