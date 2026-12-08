package drill.p07_monotonic.s1_next;

import java.util.*;
import drill.common.*;

/*
 * Daily Temperatures  (Medium)
 * Pattern: Monotonic stack and deque  >  Next greater or smaller
 *
 * PROBLEM
 * Given daily temperatures t, return an array answer where answer[i] is the number of days
 * you must wait after day i to get a strictly warmer temperature. If no warmer day ever
 * comes, answer[i] is 0.
 *
 * HINT
 * For each day, how many days until a strictly warmer temperature. The distance is index -
 * popped index.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  t = {73, 74, 75, 71, 69, 72, 76, 73}
 *     Output: {1, 1, 4, 2, 1, 1, 0, 0}
 *     Explanation: Day 0 (73) waits 1 day for 74. Day 2 (75) waits 4 days for 76. Day
 *     6 (76) never sees a warmer day.
 *
 *   Example 2
 *     Input:  t = {30, 40, 50, 60}
 *     Output: {1, 1, 1, 0}
 *
 * CONSTRAINTS
 *   - 1 <= t.length <= 10^5
 *   - 30 <= t[i] <= 100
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
