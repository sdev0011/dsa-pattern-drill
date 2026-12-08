package drill.p12_dp.s3_grid;

import java.util.*;
import drill.common.*;

/*
 * Maximal Square  (Medium)
 * Pattern: Dynamic programming  >  Grid and interval DP
 *
 * PROBLEM
 * Binary matrix of '0' and '1'. Return the area of the largest square containing only '1'.
 *
 * NOTE
 * Binary matrix. Largest square of 1s, return its area. The recurrence is the min of the
 * three already-finished neighbors, plus one.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  matrix = grid("10100", "10111", "11111", "10010")
 *     Output: 4
 *
 *   Example 2
 *     Input:  matrix = grid("01", "10")
 *     Output: 1
 *
 * CONSTRAINTS
 *   - 1 <= rows, cols <= 300
 *   - matrix[i][j] is '0' or '1'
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
public class MaximalSquare {
    public int maximalSquare(char[][] matrix) {
        throw new UnsupportedOperationException("TODO");
    }
}
