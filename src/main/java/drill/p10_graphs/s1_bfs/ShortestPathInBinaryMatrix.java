package drill.p10_graphs.s1_bfs;

import java.util.*;
import drill.common.*;

/*
 * Shortest Path in a Binary Matrix  (Medium)
 * Pattern: Graphs  >  BFS and flood fill
 *
 * PROBLEM
 * 0 is open, 1 is blocked. Move in 8 directions. Return the number of cells on the shortest
 * clear path from top-left to bottom-right (both ends count), or -1.
 *
 * NOTE
 * 8-directional, cells with 0 are open. Shortest path from the top-left to the bottom-
 * right. Length counts both ends. Blocked start returns -1.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  grid = {{0, 1}, {1, 0}}
 *     Output: 2
 *
 *   Example 2
 *     Input:  grid = {{0, 0, 0}, {1, 1, 0}, {1, 1, 0}}
 *     Output: 4
 *
 * CONSTRAINTS
 *   - 1 <= n <= 100
 *   - grid is n x n
 *   - grid[i][j] is 0 or 1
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
public class ShortestPathInBinaryMatrix {
    public int shortestPathBinaryMatrix(int[][] grid) {
        throw new UnsupportedOperationException("TODO");
    }
}
