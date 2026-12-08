package drill.p11_backtracking.s2_perm;

import java.util.*;
import drill.common.*;

/*
 * All Paths From Source to Target  (Medium)
 * Pattern: Backtracking  >  Permutations
 *
 * PROBLEM
 * graph[i] lists the nodes you can go to from node i. The graph is a directed acyclic graph
 * (no cycles) on nodes 0 to n - 1.
 *
 * Return every path from node 0 to node n - 1, in any order.
 *
 * HINT
 * DAG, edges point forward. Enumerate every path from 0 to n - 1. This is a permutation of
 * choices along edges, not of all nodes. No used-array if the graph is a DAG; the node
 * index only moves forward.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  graph = {{1, 2}, {3}, {3}, {}}
 *     Output: [[0, 1, 3], [0, 2, 3]]  (any order)
 *     Explanation: 0 -> 1 -> 3 and 0 -> 2 -> 3.
 *
 *   Example 2
 *     Input:  graph = {{4, 3, 1}, {3, 2, 4}, {3}, {4}, {}}
 *     Output: [[0, 4], [0, 3, 4], [0, 1, 3, 4], [0, 1, 2, 3, 4], [0, 1, 4]]
 *
 * CONSTRAINTS
 *   - 2 <= n <= 15
 *   - the graph is a DAG with no self-loops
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
