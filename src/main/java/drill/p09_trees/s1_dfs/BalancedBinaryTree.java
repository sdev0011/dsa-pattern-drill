package drill.p09_trees.s1_dfs;

import java.util.*;
import drill.common.*;

/*
 * Balanced Binary Tree  (Easy)
 * Pattern: Binary trees  >  DFS return plus global
 *
 * PROBLEM
 * A tree is balanced when, at every node, the heights of the two subtrees differ by at most
 * 1. O(n).
 *
 * NOTE
 * A tree is balanced when every node's subtrees differ in height by at most 1. Return -1
 * from a subtree that is already bad so you do not keep walking.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  root = [3, 9, 20, null, null, 15, 7]
 *     Output: true
 *
 *   Example 2
 *     Input:  root = [1, 2, 2, 3, 3, null, null, 4, 4]
 *     Output: false
 *
 * CONSTRAINTS
 *   - 0 <= number of nodes <= 5000
 *   - -10^4 <= node.val <= 10^4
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
public class BalancedBinaryTree {
    public boolean isBalanced(TreeNode root) {
        throw new UnsupportedOperationException("TODO");
    }
}
