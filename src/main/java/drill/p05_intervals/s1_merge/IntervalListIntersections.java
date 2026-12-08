package drill.p05_intervals.s1_merge;

import java.util.*;
import drill.common.*;

/*
 * Interval List Intersections  (Medium)
 * Pattern: Intervals  >  Sort by start and merge
 *
 * PROBLEM
 * You are given two lists of closed intervals. Each list is sorted by start and has no
 * overlaps inside it.
 *
 * Return the intersection of the two lists: every interval where some interval of the first
 * list and some interval of the second list overlap. A single shared point counts (for
 * example [5, 5]). Return the result sorted.
 *
 * HINT
 * Two lists, each internally disjoint and sorted. Return their intersections. Advance the
 * list whose current interval ends first.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  firstList = {{1, 3}, {5, 9}}, secondList = {}
 *     Output: {}
 *     Explanation: The second list is empty, so nothing can overlap and the answer is
 *     empty.
 *
 *   Example 2
 *     Input:  firstList = {{1, 10}}, secondList = {{2, 3}, {5, 6}}
 *     Output: {{2, 3}, {5, 6}}
 *
 * CONSTRAINTS
 *   - 0 <= firstList.length, secondList.length <= 1000
 *   - 0 <= start <= end <= 10^9
 *   - each list is sorted and disjoint
 *
 * Target: O(n + m) time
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
public class IntervalListIntersections {
    public int[][] intervalIntersection(int[][] firstList, int[][] secondList) {
        throw new UnsupportedOperationException("TODO");
    }
}
