package drill.p09_trees.s1_dfs;

import java.util.*;
import drill.common.*;

/*
 * Diameter of Binary Tree  (Easy)
 * Pattern: Binary trees  >  DFS return plus global
 *
 * PROBLEM
 * Given the root of a binary tree, return the length of its diameter: the number of edges
 * on the longest path between any two nodes. That path may or may not pass through the
 * root.
 *
 * HINT
 * Longest path in edges between any two nodes. The bend is recorded at each node as
 * leftHeight + rightHeight. Return the height upward, not the diameter.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  root = [1, 2, 3, 4, 5]
 *     Output: 3
 *     Explanation: The longest path is 4 -> 2 -> 1 -> 3 (or 5 -> 2 -> 1 -> 3), which
 *     has 3 edges.
 *
 *   Example 2
 *     Input:  root = [1, 2]
 *     Output: 1
 *
 * CONSTRAINTS
 *   - 1 <= number of nodes <= 10^4
 *   - -100 <= node.val <= 100
 *
 * Target: O(n) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * The tree is an n-ary graph with cycles. The recursion is no longer a tree DFS. Mark
 * visited, or you will not terminate.
 *   Which line of your code breaks?
 */
public class DiameterOfBinaryTree {
    public int diameterOfBinaryTree(TreeNode root) {
        throw new UnsupportedOperationException("TODO");
    }
}
