package drill.p10_graphs.s4_short;

import java.util.*;
import drill.common.*;

/*
 * Path With Minimum Effort  (Medium)
 * Pattern: Graphs  >  Weighted shortest path
 *
 * PROBLEM
 * heights is a grid of cell heights. You start at the top-left cell and want to reach the
 * bottom-right cell, moving up, down, left or right.
 *
 * The effort of a route is the largest absolute height difference between two consecutive
 * cells on it. Return the minimum effort of any route.
 *
 * HINT
 * Grid, move 4 ways. Effort of a path is the maximum absolute height difference along it.
 * Minimize that effort. Same heap, but the relaxation is max(soFar, |h[u]-h[v]|), not a
 * sum.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  heights = {{1, 2, 2}, {3, 8, 2}, {5, 3, 5}}
 *     Output: 2
 *     Explanation: The route 1 -> 3 -> 5 -> 3 -> 5 never climbs or drops by more than
 *     2.
 *
 *   Example 2
 *     Input:  heights = {{1, 2, 3}, {3, 8, 4}, {5, 3, 5}}
 *     Output: 1
 *
 * CONSTRAINTS
 *   - 1 <= rows, cols <= 100
 *   - 1 <= heights[i][j] <= 10^6
 *
 * Target: O(nm log (nm)) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * The cost of a path is the maximum edge on it, not the sum (path with minimum effort). The
 * relaxation becomes max(dist[u], edge) < dist[v]. The heap structure stays.
 *   Which line of your code breaks?
 */
public class PathWithMinimumEffort {
    public int minimumEffortPath(int[][] heights) {
        throw new UnsupportedOperationException("TODO");
    }
}
