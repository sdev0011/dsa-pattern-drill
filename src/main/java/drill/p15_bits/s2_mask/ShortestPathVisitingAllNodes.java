package drill.p15_bits.s2_mask;

import java.util.*;
import drill.common.*;

/*
 * Shortest Path Visiting All Nodes  (Hard)
 * Pattern: Bits  >  Bitmasks
 *
 * PROBLEM
 * Undirected connected graph, n <= 12; graph[i] lists i's neighbours. Start anywhere,
 * revisits allowed. Return the length (edges) of the shortest walk that visits every node.
 *
 * NOTE
 * Undirected connected graph, n <= 12. Shortest path that visits every node, revisits
 * allowed. BFS on (node, visited mask), not a permutation search. The mask is only the
 * visited set.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  graph = {{1, 2, 3}, {0}, {0}, {0}}
 *     Output: 4
 *
 *   Example 2
 *     Input:  graph = {{1}, {0, 2, 4}, {1, 3, 4}, {2}, {1, 2}}
 *     Output: 4
 *
 * CONSTRAINTS
 *   - 1 <= n <= 12
 *   - graph[i] does not contain i
 *   - the graph is undirected and connected
 *
 * Target: O(n^2 * 2^n) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * n is 40. A mask of visited items is impossible. Say the bound and look for a different
 * state (meet in the middle splits 40 into two 20s).
 *   Which line of your code breaks?
 */
public class ShortestPathVisitingAllNodes {
    public int shortestPathLength(int[][] graph) {
        throw new UnsupportedOperationException("TODO");
    }
}
