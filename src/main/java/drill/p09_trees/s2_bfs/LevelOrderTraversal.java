package drill.p09_trees.s2_bfs;

import java.util.*;
import drill.common.*;

/*
 * Binary Tree Level Order Traversal  (Medium)
 * Pattern: Binary trees  >  Level BFS
 *
 * PROBLEM
 * Given the root of a binary tree, return its node values level by level: first the root,
 * then all nodes at depth 1 from left to right, then depth 2, and so on. Each level is its
 * own list.
 *
 * HINT
 * Return a list per level, left to right. Snapshot the queue size.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  root = [3, 9, 20, null, null, 15, 7]
 *     Output: [[3], [9, 20], [15, 7]]
 *     Explanation: Level 0 is [3], level 1 is [9, 20], and level 2 is [15, 7].
 *
 *   Example 2
 *     Input:  root = [1]
 *     Output: [[1]]
 *
 * CONSTRAINTS
 *   - 0 <= number of nodes <= 2000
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
public class LevelOrderTraversal {
    public List<List<Integer>> levelOrder(TreeNode root) {
        throw new UnsupportedOperationException("TODO");
    }
}
