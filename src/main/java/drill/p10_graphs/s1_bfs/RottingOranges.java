package drill.p10_graphs.s1_bfs;

import java.util.*;
import drill.common.*;

/*
 * Rotting Oranges  (Medium)
 * Pattern: Graphs  >  BFS and flood fill
 *
 * PROBLEM
 * Each cell of the grid is 0 (empty), 1 (fresh orange) or 2 (rotten orange). Every minute,
 * each fresh orange that is next to a rotten one (up, down, left or right) becomes rotten.
 *
 * Return the number of minutes until no fresh orange is left. If some fresh orange can
 * never rot, return -1. If there are no fresh oranges at the start, return 0.
 *
 * HINT
 * Multi-source BFS from every rotten orange. Each minute is one level. If a fresh orange
 * remains at distance -1, return -1. An isolated fresh orange is not distance 0.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  grid = {{2, 1, 1}, {1, 1, 0}, {0, 1, 1}}
 *     Output: 4
 *     Explanation: The rot spreads from the top-left corner and takes 4 minutes to
 *     reach the bottom-right orange.
 *
 *   Example 2
 *     Input:  grid = {{2, 1, 1}, {0, 1, 1}, {1, 0, 1}}
 *     Output: -1
 *
 * CONSTRAINTS
 *   - 1 <= rows, cols <= 10
 *   - grid[i][j] is 0, 1 or 2
 *
 * Target: O(rows * cols) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * Moving onto a cell has cost 0 or 1. Plain BFS is wrong. 0-1 BFS (deque) is the
 * replacement, in the shortest-path subpattern.
 *   Which line of your code breaks?
 */
public class RottingOranges {
    public int orangesRotting(int[][] grid) {
        throw new UnsupportedOperationException("TODO");
    }
}
