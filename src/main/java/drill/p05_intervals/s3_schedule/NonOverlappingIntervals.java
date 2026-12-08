package drill.p05_intervals.s3_schedule;

import java.util.*;
import drill.common.*;

/*
 * Non-overlapping Intervals  (Medium)
 * Pattern: Intervals  >  Schedule by earliest end
 *
 * PROBLEM
 * Given an array of intervals, return the minimum number of intervals you must remove so
 * that the rest do not overlap. Intervals that only touch ([1, 2] and [2, 3]) do not count
 * as overlapping.
 *
 * HINT
 * Minimum number of intervals to remove so the rest do not overlap. Compute how many you
 * can keep, then subtract from n.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  intervals = {{1, 2}, {2, 3}, {3, 4}, {1, 3}}
 *     Output: 1
 *     Explanation: Remove [1, 3]. The remaining [1,2], [2,3], [3,4] only touch each
 *     other.
 *
 *   Example 2
 *     Input:  intervals = {{1, 2}, {1, 2}, {1, 2}}
 *     Output: 2
 *
 * CONSTRAINTS
 *   - 1 <= intervals.length <= 10^5
 *   - -5 * 10^4 <= start < end <= 5 * 10^4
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
