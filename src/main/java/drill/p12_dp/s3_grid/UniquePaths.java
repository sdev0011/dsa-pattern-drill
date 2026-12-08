package drill.p12_dp.s3_grid;

import java.util.*;
import drill.common.*;

/*
 * Unique Paths  (Easy)
 * Pattern: Dynamic programming  >  Grid and interval DP
 *
 * PROBLEM
 * A robot sits at the top-left corner of an m x n grid and can only move right or down.
 * Count the different paths it can take to the bottom-right corner.
 *
 * HINT
 * Grid, only right and down. Count paths to the bottom-right. Obstacles, if present, zero
 * out that cell and do not arrive through it.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  m = 3, n = 7
 *     Output: 28
 *     Explanation: The robot makes 2 down moves and 6 right moves in some order: C(8,
 *     2) = 28 ways.
 *
 *   Example 2
 *     Input:  m = 3, n = 2
 *     Output: 3
 *
 * CONSTRAINTS
 *   - 1 <= m, n <= 100
 *   - the answer is at most 2 * 10^9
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
public class UniquePaths {
    public int uniquePaths(int m, int n) {
        throw new UnsupportedOperationException("TODO");
    }
}
