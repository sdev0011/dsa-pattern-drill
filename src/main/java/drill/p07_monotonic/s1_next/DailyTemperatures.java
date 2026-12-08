package drill.p07_monotonic.s1_next;

import java.util.*;
import drill.common.*;

/*
 * Daily Temperatures  (Medium)
 * Pattern: Monotonic stack and deque  >  Next greater or smaller
 *
 * For each day, how many days until a strictly warmer temperature. The distance is index -
 * popped index.
 *
 * CONTRACT
 * answer[i] = number of days after day i until a strictly warmer temperature, or 0 if none.
 *
 * Target: O(n) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * You need the sum of subarray minimums. The nearest strictly-smaller indexes on both sides
 * give the span where i is the minimum. Watch duplicates: one side strict, the other side
 * lenient, or you double-count equal mins.
 *   Which line of your code breaks?
 */
public class DailyTemperatures {
    public int[] dailyTemperatures(int[] t) {
        throw new UnsupportedOperationException("TODO");
    }
}
