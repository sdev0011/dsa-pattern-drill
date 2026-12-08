package drill.p12_dp.s3_grid;

import java.util.*;
import drill.common.*;

/*
 * Minimum Path Sum  (Medium)
 * Pattern: Dynamic programming  >  Grid and interval DP
 *
 * PROBLEM
 * Non-negative grid. Moving only right or down, return the minimum sum of a path from top-
 * left to bottom-right (both ends included).
 *
 * NOTE
 * Non-negative grid, right and down, minimize the sum. In-place overwrite of the grid is
 * allowed only if the caller does not need it.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  grid = {{1, 3, 1}, {1, 5, 1}, {4, 2, 1}}
 *     Output: 7
 *
 *   Example 2
 *     Input:  grid = {{1, 2, 3}, {4, 5, 6}}
 *     Output: 12
 *
 * CONSTRAINTS
 *   - 1 <= rows, cols <= 200
 *   - 0 <= grid[i][j] <= 200
 *
 * Target: O(nm) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * The grid path may move in all four directions. Left/top DP is wrong. That is a shortest
 * path on a graph.
 *   Which line of your code breaks?
 */
public class MinimumPathSum {
    public int minPathSum(int[][] grid) {
        throw new UnsupportedOperationException("TODO");
    }
}
