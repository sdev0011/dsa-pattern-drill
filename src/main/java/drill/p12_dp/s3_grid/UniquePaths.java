package drill.p12_dp.s3_grid;

import java.util.*;
import drill.common.*;

/*
 * Unique Paths  (Easy)
 * Pattern: Dynamic programming  >  Grid and interval DP
 *
 * Grid, only right and down. Count paths to the bottom-right. Obstacles, if present, zero
 * out that cell and do not arrive through it.
 *
 * CONTRACT
 * m rows by n columns. Moving only right or down, count paths from top-left to bottom-
 * right. Fits in int.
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
