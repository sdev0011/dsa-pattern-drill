package drill.p12_dp.s3_grid;

import java.util.*;
import drill.common.*;

/*
 * Minimum Path Sum  (Medium)
 * Pattern: Dynamic programming  >  Grid and interval DP
 *
 * PROBLEM
 * Given a grid of non-negative numbers, find a path from the top-left corner to the bottom-
 * right corner, moving only right or down, that minimises the sum of the numbers on it
 * (both corners included). Return that sum.
 *
 * HINT
 * Non-negative grid, right and down, minimize the sum. In-place overwrite of the grid is
 * allowed only if the caller does not need it.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  grid = {{1, 3, 1}, {1, 5, 1}, {4, 2, 1}}
 *     Output: 7
 *     Explanation: The path 1 -> 3 -> 1 -> 1 -> 1 adds up to 7.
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
