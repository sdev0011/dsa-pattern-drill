package drill.p10_graphs.s3_uf;

import java.util.*;
import drill.common.*;

/*
 * Redundant Connection  (Medium)
 * Pattern: Graphs  >  Union-find
 *
 * PROBLEM
 * A tree with n nodes labelled 1 to n had one extra edge added, so the graph now has
 * exactly one cycle. The edges are given in a list.
 *
 * Return an edge you can remove so the rest is a tree again. If several edges would work,
 * return the one that appears last in the input.
 *
 * HINT
 * An undirected tree plus one extra edge. Return the edge that closes the cycle, preferring
 * the one that appears last in the input. union returns false on that edge.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  edges = {{1, 2}, {1, 3}, {2, 3}}
 *     Output: {2, 3}
 *     Explanation: 1-2, 1-3 and 2-3 form a triangle. Any of them could go, and 2-3 is
 *     the last one listed.
 *
 *   Example 2
 *     Input:  edges = {{1, 2}, {2, 3}, {3, 4}, {1, 4}, {1, 5}}
 *     Output: {1, 4}
 *
 * CONSTRAINTS
 *   - 3 <= n <= 1000
 *   - edges.length == n
 *   - 1 <= a, b <= n, a != b
 *   - no repeated edges; the graph is connected
 *
 * Target: O(n) nearly, with inverse Ackermann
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
public class RedundantConnection {
    public int[] findRedundantConnection(int[][] edges) {
        throw new UnsupportedOperationException("TODO");
    }
}
