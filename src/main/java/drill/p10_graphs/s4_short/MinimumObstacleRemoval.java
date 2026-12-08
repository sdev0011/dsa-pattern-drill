package drill.p10_graphs.s4_short;

import java.util.*;
import drill.common.*;

/*
 * Minimum Obstacle Removal  (Hard)
 * Pattern: Graphs  >  Weighted shortest path
 *
 * PROBLEM
 * grid has 0 for an empty cell and 1 for an obstacle. You move up, down, left or right.
 * Stepping onto an obstacle removes it at a cost of 1; stepping onto an empty cell is free.
 *
 * Return the minimum number of obstacles you must remove to get from the top-left to the
 * bottom-right cell. Both corners are always empty.
 *
 * HINT
 * Grid, removing an obstacle costs 1, an empty step costs 0. Shortest path. 0-1 BFS.
 * Dijkstra is correct and slower; plain BFS is wrong.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  grid = {{0, 1, 1}, {1, 1, 0}, {1, 1, 0}}
 *     Output: 2
 *     Explanation: Every route has to break through at least two obstacles.
 *
 *   Example 2
 *     Input:  grid = {{0, 1, 0, 0, 0}, {0, 1, 0, 1, 0}, {0, 0, 0, 1, 0}}
 *     Output: 0
 *
 * CONSTRAINTS
 *   - 1 <= rows, cols and rows * cols <= 10^5
 *   - grid[i][j] is 0 or 1
 *   - grid[0][0] == grid[rows - 1][cols - 1] == 0
 *
 * Target: O(nm) time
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
public class MinimumObstacleRemoval {
    public int minimumObstacles(int[][] grid) {
        throw new UnsupportedOperationException("TODO");
    }
}
