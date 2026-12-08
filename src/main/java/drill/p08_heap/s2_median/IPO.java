package drill.p08_heap.s2_median;

import java.util.*;
import drill.common.*;

/*
 * IPO  (Hard)
 * Pattern: Heaps  >  Two heaps
 *
 * k distinct projects. You gain profit as capital. At each step you may only start a
 * project whose capital requirement you already meet. Maximize final capital.
 *
 * CONTRACT
 * You start with capital w and may finish at most k distinct projects, one after another.
 * Project i needs capital[i] to start and adds profits[i] to your capital when done. Return
 * the final capital.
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
