package drill.p10_graphs.s4_short;

import java.util.*;
import drill.common.*;

/*
 * Minimum Obstacle Removal  (Hard)
 * Pattern: Graphs  >  Weighted shortest path
 *
 * PROBLEM
 * grid of 0 (empty) and 1 (obstacle); the corners are 0. Move 4 ways; stepping onto an
 * obstacle removes it at cost 1, stepping onto an empty cell is free. Return the minimum
 * obstacles removed to reach the bottom-right from the top-left.
 *
 * NOTE
 * Grid, removing an obstacle costs 1, an empty step costs 0. Shortest path. 0-1 BFS.
 * Dijkstra is correct and slower; plain BFS is wrong.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  grid = {{0, 1, 1}, {1, 1, 0}, {1, 1, 0}}
 *     Output: 2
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
