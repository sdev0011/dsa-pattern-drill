package drill.p05_intervals.s3_schedule;

import java.util.*;
import drill.common.*;

/*
 * Non-overlapping Intervals  (Medium)
 * Pattern: Intervals  >  Schedule by earliest end
 *
 * Minimum number of intervals to remove so the rest do not overlap. Compute how many you
 * can keep, then subtract from n.
 *
 * CONTRACT
 * Intervals that only touch ([1,2] and [2,3]) do not overlap. Return the minimum number to
 * remove so the rest do not overlap.
 *
 * Target: O(n log n) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * Each taken interval produces a value, not a count of 1. Earliest-end is no longer
 * optimal. That is weighted interval scheduling: sort by end, binary search the previous
 * compatible, then DP.
 *   Which line of your code breaks?
 */
public class NonOverlappingIntervals {
    public int eraseOverlapIntervals(int[][] intervals) {
        throw new UnsupportedOperationException("TODO");
    }
}
