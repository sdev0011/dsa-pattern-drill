package drill.p09_trees.s3_path;

import java.util.*;
import drill.common.*;

/*
 * Path Sum  (Easy)
 * Pattern: Binary trees  >  Root-to-node paths
 *
 * PROBLEM
 * Given the root of a binary tree and an integer targetSum, return true if there is a root-
 * to-leaf path whose values add up to targetSum. A leaf is a node with no children. An
 * empty tree has no paths.
 *
 * HINT
 * Does any root-to-leaf path sum to target? A null child is not a failed leaf. Check the
 * leaf, then subtract on the way back if you mutate a remaining sum.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  root = [5, 4, 8, 11, null, 13, 4, 7, 2, null, null, null, 1], targetSum = 22
 *     Output: true
 *     Explanation: The path 5 -> 4 -> 11 -> 2 adds up to 22.
 *
 *   Example 2
 *     Input:  root = [1, 2, 3], targetSum = 5
 *     Output: false
 *
 * CONSTRAINTS
 *   - 0 <= number of nodes <= 5000
 *   - -1000 <= node.val <= 1000
 *   - -1000 <= targetSum <= 1000
 *
 * Target: O(n) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * Paths may bend through a parent (maximum path sum). A root-to-node prefix cannot
 * represent that. Use the DFS return-plus-global template.
 *   Which line of your code breaks?
 */
public class PathSum {
    public boolean hasPathSum(TreeNode root, int targetSum) {
        throw new UnsupportedOperationException("TODO");
    }
}
