package drill.p05_intervals.s1_merge;

import java.util.*;
import drill.common.*;

/*
 * Merge Intervals  (Medium)
 * Pattern: Intervals  >  Sort by start and merge
 *
 * PROBLEM
 * Closed intervals {start, end}, in any order. Merge every pair that overlaps or touches
 * ([1,4] and [4,5] become [1,5]). Return the merged list sorted by start.
 *
 * NOTE
 * Closed intervals. Merge every pair that overlaps or touches. Return the merged list.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  intervals = {{1, 3}, {2, 6}, {8, 10}, {15, 18}}
 *     Output: {{1, 6}, {8, 10}, {15, 18}}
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
