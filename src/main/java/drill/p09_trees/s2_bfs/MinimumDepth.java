package drill.p09_trees.s2_bfs;

import java.util.*;
import drill.common.*;

/*
 * Minimum Depth of Binary Tree  (Easy)
 * Pattern: Binary trees  >  Level BFS
 *
 * PROBLEM
 * Given a binary tree, return its minimum depth: the number of nodes on the shortest path
 * from the root down to the nearest leaf. A leaf is a node with no children. A node with
 * only one child is not a leaf. An empty tree has depth 0.
 *
 * HINT
 * Shortest path in nodes from the root down to a leaf. BFS returns at the first leaf. A
 * one-child node is not a leaf.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  root = [3, 9, 20, null, null, 15, 7]
 *     Output: 2
 *     Explanation: The nearest leaf is 9, reached by the path 3 -> 9, which has 2
 *     nodes.
 *
 *   Example 2
 *     Input:  root = [2, null, 3, null, 4, null, 5, null, 6]
 *     Output: 5
 *
 * CONSTRAINTS
 *   - 0 <= number of nodes <= 10^5
 *   - -1000 <= node.val <= 1000
 *
 * Target: O(n) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * Edge weights appear. Level order is no longer distance. Switch to Dijkstra or 0-1 BFS.
 *   Which line of your code breaks?
 */
public class MinimumDepth {
    public int minDepth(TreeNode root) {
        throw new UnsupportedOperationException("TODO");
    }
}
