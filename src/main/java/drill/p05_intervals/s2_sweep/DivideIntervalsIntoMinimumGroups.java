package drill.p05_intervals.s2_sweep;

import java.util.*;
import drill.common.*;

/*
 * Divide Intervals Into Minimum Groups  (Medium)
 * Pattern: Intervals  >  Line sweep
 *
 * PROBLEM
 * Closed intervals: [1,5] and [5,8] intersect (they share 5). Split them into the fewest
 * groups so that no two intervals in a group intersect. Return that number.
 *
 * NOTE
 * Same proof as Meeting Rooms II. If that is not obvious in half a minute, the pattern is
 * not automatic yet.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  intervals = {{5, 10}, {6, 8}, {1, 5}, {2, 3}, {1, 10}}
 *     Output: 3
 *
 *   Example 2
 *     Input:  intervals = {{1, 3}, {5, 6}, {8, 10}, {11, 13}}
 *     Output: 1
 *
 * CONSTRAINTS
 *   - 1 <= intervals.length <= 10^5
 *   - 1 <= left <= right <= 10^6
 *
 * Target: O(n log n) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * Each interval has a different weight and you need the covered length, not the depth.
 * Store +w and -w, and add depth * (time - prevTime) only when depth > 0.
 *   Which line of your code breaks?
 */
public class DivideIntervalsIntoMinimumGroups {
    public int minGroups(int[][] intervals) {
        throw new UnsupportedOperationException("TODO");
    }
}
