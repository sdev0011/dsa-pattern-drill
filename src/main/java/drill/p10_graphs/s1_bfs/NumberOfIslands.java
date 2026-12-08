package drill.p10_graphs.s1_bfs;

import java.util.*;
import drill.common.*;

/*
 * Number of Islands  (Medium)
 * Pattern: Graphs  >  BFS and flood fill
 *
 * PROBLEM
 * You are given a grid of '1' (land) and '0' (water). An island is a group of land cells
 * connected horizontally or vertically (not diagonally). Count the islands. Everything
 * outside the grid is water.
 *
 * HINT
 * Grid of 1s and 0s, 4-directional. Count components. Mark cells as seen when you enter
 * them so the recursion does not count an island twice.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  grid = ["11110",
 *                      "11010",
 *                      "11000",
 *                      "00000"]
 *     Output: 1
 *     Explanation: All the land cells are connected to each other, so there is one
 *     island.
 *
 *   Example 2
 *     Input:  grid = ["11000",
 *                      "11000",
 *                      "00100",
 *                      "00011"]
 *     Output: 3
 *
 * CONSTRAINTS
 *   - 1 <= rows, cols <= 300
 *   - grid[i][j] is '0' or '1'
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
public class NumberOfIslands {
    public int numIslands(char[][] grid) {
        throw new UnsupportedOperationException("TODO");
    }
}
