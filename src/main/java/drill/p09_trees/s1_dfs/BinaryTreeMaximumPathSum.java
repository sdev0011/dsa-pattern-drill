package drill.p09_trees.s1_dfs;

import java.util.*;
import drill.common.*;

/*
 * Binary Tree Maximum Path Sum  (Hard)
 * Pattern: Binary trees  >  DFS return plus global
 *
 * PROBLEM
 * A path in a binary tree is a sequence of nodes where each pair of neighbours is joined by
 * an edge. No node appears twice, and the path does not have to pass through the root. The
 * path sum is the sum of the node values on it.
 *
 * Given the root (values may be negative), return the maximum path sum of any non-empty
 * path.
 *
 * HINT
 * A path may start and end anywhere. Negative children are refused. The bend is global; the
 * return is one chain. An all-negative tree must still return the largest node.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  root = [1, 2, 3]
 *     Output: 6
 *     Explanation: The path 2 -> 1 -> 3 has sum 6.
 *
 *   Example 2
 *     Input:  root = [-10, 9, 20, null, null, 15, 7]
 *     Output: 42
 *
 * CONSTRAINTS
 *   - 1 <= number of nodes <= 3 * 10^4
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
 * The tree is an n-ary graph with cycles. The recursion is no longer a tree DFS. Mark
 * visited, or you will not terminate.
 *   Which line of your code breaks?
 */
public class BinaryTreeMaximumPathSum {
    public int maxPathSum(TreeNode root) {
        throw new UnsupportedOperationException("TODO");
    }
}
