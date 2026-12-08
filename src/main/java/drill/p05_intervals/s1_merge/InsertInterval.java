package drill.p05_intervals.s1_merge;

import java.util.*;
import drill.common.*;

/*
 * Insert Interval  (Medium)
 * Pattern: Intervals  >  Sort by start and merge
 *
 * PROBLEM
 * You are given a list of intervals that is already sorted by start and has no overlaps,
 * plus one new interval.
 *
 * Insert the new interval so the list stays sorted and non-overlapping, merging it with
 * every interval it overlaps or touches. Return the resulting list. Aim for a single linear
 * pass, without sorting.
 *
 * HINT
 * The list is already sorted and disjoint. Insert one interval and merge only what it
 * touches. Do not sort if you can write the linear scan.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  intervals = {{1, 3}, {6, 9}}, newInterval = {2, 5}
 *     Output: {{1, 5}, {6, 9}}
 *     Explanation: {2, 5} overlaps {1, 3}, so they merge into {1, 5}. {6, 9} is
 *     untouched.
 *
 *   Example 2
 *     Input:  intervals = {{1, 2}, {3, 5}, {6, 7}, {8, 10}, {12, 16}}, newInterval = {4, 8}
 *     Output: {{1, 2}, {3, 10}, {12, 16}}
 *
 * CONSTRAINTS
 *   - 0 <= intervals.length <= 10^4
 *   - 0 <= start <= end <= 10^5
 *   - intervals is sorted by start and disjoint
 *
 * Target: O(n) time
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
public class InsertInterval {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        throw new UnsupportedOperationException("TODO");
    }
}
