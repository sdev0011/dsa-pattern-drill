package drill.p10_graphs.s3_uf;

import java.util.*;
import drill.common.*;

/*
 * Number of Provinces  (Medium)
 * Pattern: Graphs  >  Union-find
 *
 * PROBLEM
 * There are n cities. isConnected[i][j] is 1 if city i and city j are directly connected,
 * and 0 otherwise. A province is a group of cities connected directly or through other
 * cities.
 *
 * Return the number of provinces.
 *
 * HINT
 * n cities, an adjacency matrix of friendships. Count connected components. Union each
 * edge, or BFS. If the matrix is dense, say the O(n^2) cost of reading it.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  isConnected = {{1, 1, 0}, {1, 1, 0}, {0, 0, 1}}
 *     Output: 2
 *     Explanation: Cities 0 and 1 form one province. City 2 is on its own.
 *
 *   Example 2
 *     Input:  isConnected = {{1, 0, 0}, {0, 1, 0}, {0, 0, 1}}
 *     Output: 3
 *
 * CONSTRAINTS
 *   - 1 <= n <= 200
 *   - isConnected[i][j] is 0 or 1
 *   - isConnected[i][i] == 1 and the matrix is symmetric
 *
 * Target: O(n^2) time to read the matrix
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * You need the actual shortest path or the list of edges in a component's spanning tree in
 * order. Union-find drops path information. BFS or Kruskal with an edge list is the
 * replacement.
 *   Which line of your code breaks?
 */
public class NumberOfProvinces {
    public int findCircleNum(int[][] isConnected) {
        throw new UnsupportedOperationException("TODO");
    }
}
