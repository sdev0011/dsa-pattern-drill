package drill.p05_intervals.s1_merge;

import java.util.*;
import drill.common.*;

/*
 * Merge Intervals  (Medium)
 * Pattern: Intervals  >  Sort by start and merge
 *
 * PROBLEM
 * You are given an array of closed intervals, where intervals[i] = {start, end} and both
 * ends are included. The intervals are in no particular order.
 *
 * Merge every group of intervals that overlap or touch ([1,4] and [4,5] touch at 4 and
 * become [1,5]). Return the merged intervals sorted by start.
 *
 * HINT
 * Closed intervals. Merge every pair that overlaps or touches. Return the merged list.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  intervals = {{1, 3}, {2, 6}, {8, 10}, {15, 18}}
 *     Output: {{1, 6}, {8, 10}, {15, 18}}
 *     Explanation: [1,3] and [2,6] overlap, so they become [1,6]. [8,10] and [15,18]
 *     do not overlap anything.
 *
 *   Example 2
 *     Input:  intervals = {{1, 4}, {4, 5}}
 *     Output: {{1, 5}}
 *
 * CONSTRAINTS
 *   - 1 <= intervals.length <= 10^4
 *   - 0 <= start <= end <= 10^4
 *
 * Target: O(n log n) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * You need the maximum number of intervals stacked at one time. Merging throws that
 * information away. Switch to a sweep.
 *   Which line of your code breaks?
 */
public class MergeIntervals {
    public int[][] merge(int[][] intervals) {
        throw new UnsupportedOperationException("TODO");
    }
}
