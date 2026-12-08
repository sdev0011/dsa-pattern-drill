package drill.p15_bits.s2_mask;

import java.util.*;
import drill.common.*;

/*
 * Shortest Path Visiting All Nodes  (Hard)
 * Pattern: Bits  >  Bitmasks
 *
 * Undirected connected graph, n <= 12. Shortest path that visits every node, revisits
 * allowed. BFS on (node, visited mask), not a permutation search. The mask is only the
 * visited set.
 *
 * CONTRACT
 * Undirected connected graph, n <= 12; graph[i] lists i's neighbours. Start anywhere,
 * revisits allowed. Return the length (edges) of the shortest walk that visits every node.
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
