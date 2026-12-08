package drill.p09_trees.s1_dfs;

import java.util.*;
import drill.common.*;

/*
 * Lowest Common Ancestor  (Medium)
 * Pattern: Binary trees  >  DFS return plus global
 *
 * PROBLEM
 * Given the root of a binary tree (not a binary search tree) and two different nodes p and
 * q that are both in the tree, return their lowest common ancestor: the deepest node that
 * has both p and q in its subtree. A node counts as an ancestor of itself.
 *
 * HINT
 * Distinct existing nodes p and q. If this template is for a BST, the values decide the
 * side and you do not need a full recursion. Know which prompt you were given.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  root = [3, 5, 1, 6, 2, 0, 8, null, null, 7, 4], p = 5, q = 1
 *     Output: 3
 *     Explanation: 5 is in the left subtree of 3 and 1 is in the right subtree, so 3
 *     is the deepest node that has both below it.
 *
 *   Example 2
 *     Input:  same tree, p = 5, q = 4
 *     Output: 5 (a node is its own ancestor)
 *
 * CONSTRAINTS
 *   - 2 <= number of nodes <= 10^5
 *   - -10^9 <= node.val <= 10^9, all distinct
 *   - p != q, and both are in the tree
 *
 * Target: O(n) time, O(h) stack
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
public class LowestCommonAncestor {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        throw new UnsupportedOperationException("TODO");
    }
}
