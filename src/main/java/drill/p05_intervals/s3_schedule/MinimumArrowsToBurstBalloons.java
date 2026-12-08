package drill.p05_intervals.s3_schedule;

import java.util.*;
import drill.common.*;

/*
 * Minimum Number of Arrows  (Medium)
 * Pattern: Intervals  >  Schedule by earliest end
 *
 * PROBLEM
 * Balloons are taped to a wall. Balloon i stretches horizontally from xstart to xend, both
 * included. An arrow shot straight up at position x bursts every balloon with xstart <= x
 * <= xend, and keeps going.
 *
 * Return the minimum number of arrows needed to burst every balloon. Coordinates cover the
 * whole int range, so compare with Integer.compare, not by subtracting.
 *
 * HINT
 * Balloons are closed intervals. An arrow at x bursts every balloon that contains x.
 * Sorting by end and shooting at the end is the same earliest-end scan. Touching balloons
 * share an arrow.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  points = {{10, 16}, {2, 8}, {1, 6}, {7, 12}}
 *     Output: 2
 *     Explanation: One arrow at x = 6 bursts [2,8] and [1,6]. A second at x = 11
 *     bursts [10,16] and [7,12].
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
