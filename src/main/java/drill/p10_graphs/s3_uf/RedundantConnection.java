package drill.p10_graphs.s3_uf;

import java.util.*;
import drill.common.*;

/*
 * Redundant Connection  (Medium)
 * Pattern: Graphs  >  Union-find
 *
 * An undirected tree plus one extra edge. Return the edge that closes the cycle, preferring
 * the one that appears last in the input. union returns false on that edge.
 *
 * CONTRACT
 * Nodes 1..n. edges form a tree plus one extra edge. Return the edge that can be removed to
 * leave a tree; if several could, return the one that appears last in the input.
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
