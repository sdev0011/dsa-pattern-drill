package drill.p05_intervals.s2_sweep;

import java.util.*;
import drill.common.*;

/*
 * Divide Intervals Into Minimum Groups  (Medium)
 * Pattern: Intervals  >  Line sweep
 *
 * Same proof as Meeting Rooms II. If that is not obvious in half a minute, the pattern is
 * not automatic yet.
 *
 * CONTRACT
 * Closed intervals: [1,5] and [5,8] intersect (they share 5). Split them into the fewest
 * groups so that no two intervals in a group intersect. Return that number.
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
