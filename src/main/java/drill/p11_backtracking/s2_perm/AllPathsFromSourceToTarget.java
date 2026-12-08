package drill.p11_backtracking.s2_perm;

import java.util.*;
import drill.common.*;

/*
 * All Paths From Source to Target  (Medium)
 * Pattern: Backtracking  >  Permutations
 *
 * DAG, edges point forward. Enumerate every path from 0 to n - 1. This is a permutation of
 * choices along edges, not of all nodes. No used-array if the graph is a DAG; the node
 * index only moves forward.
 *
 * CONTRACT
 * graph[i] lists the nodes i has an edge to. The graph is a DAG on 0..n-1. Return every
 * path from 0 to n - 1, in any order.
 *
 * Target: O(paths * length) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * You only need the next permutation in lexicographic order, not all of them. That is an
 * in-place pivot swap, not a search tree.
 *   Which line of your code breaks?
 */
public class AllPathsFromSourceToTarget {
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        throw new UnsupportedOperationException("TODO");
    }
}
