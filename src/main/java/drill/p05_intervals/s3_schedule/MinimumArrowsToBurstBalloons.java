package drill.p05_intervals.s3_schedule;

import java.util.*;
import drill.common.*;

/*
 * Minimum Number of Arrows  (Medium)
 * Pattern: Intervals  >  Schedule by earliest end
 *
 * PROBLEM
 * points[i] = {xstart, xend}, closed. An arrow shot at x bursts every balloon with xstart
 * <= x <= xend. Return the minimum arrows. Coordinates span the whole int range: a
 * comparator written as a - b overflows.
 *
 * NOTE
 * Balloons are closed intervals. An arrow at x bursts every balloon that contains x.
 * Sorting by end and shooting at the end is the same earliest-end scan. Touching balloons
 * share an arrow.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  points = {{10, 16}, {2, 8}, {1, 6}, {7, 12}}
 *     Output: 2
 *
 *   Example 2
 *     Input:  points = {{1, 2}, {3, 4}, {5, 6}, {7, 8}}
 *     Output: 4
 *
 * CONSTRAINTS
 *   - 1 <= points.length <= 10^5
 *   - -2^31 <= xstart <= xend <= 2^31 - 1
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
public class MinimumArrowsToBurstBalloons {
    public int findMinArrowShots(int[][] points) {
        throw new UnsupportedOperationException("TODO");
    }
}
