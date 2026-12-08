package drill.p10_graphs.s1_bfs;

import java.util.*;
import drill.common.*;

/*
 * Rotting Oranges  (Medium)
 * Pattern: Graphs  >  BFS and flood fill
 *
 * PROBLEM
 * 0 empty, 1 fresh, 2 rotten. Each minute, every fresh orange next to a rotten one (4
 * directions) rots. Return the minutes until no fresh orange remains, or -1 if some never
 * rots.
 *
 * NOTE
 * Multi-source BFS from every rotten orange. Each minute is one level. If a fresh orange
 * remains at distance -1, return -1. An isolated fresh orange is not distance 0.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  grid = {{2, 1, 1}, {1, 1, 0}, {0, 1, 1}}
 *     Output: 4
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
