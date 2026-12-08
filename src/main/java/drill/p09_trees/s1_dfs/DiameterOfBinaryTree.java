package drill.p09_trees.s1_dfs;

import java.util.*;
import drill.common.*;

/*
 * Diameter of Binary Tree  (Easy)
 * Pattern: Binary trees  >  DFS return plus global
 *
 * PROBLEM
 * Return the number of edges on the longest path between any two nodes. The path need not
 * pass the root.
 *
 * NOTE
 * Longest path in edges between any two nodes. The bend is recorded at each node as
 * leftHeight + rightHeight. Return the height upward, not the diameter.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  root = [1, 2, 3, 4, 5]
 *     Output: 3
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
