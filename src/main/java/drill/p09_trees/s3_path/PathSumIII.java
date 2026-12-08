package drill.p09_trees.s3_path;

import java.util.*;
import drill.common.*;

/*
 * Path Sum III  (Medium)
 * Pattern: Binary trees  >  Root-to-node paths
 *
 * PROBLEM
 * Count downward paths (parent to child, starting and ending anywhere) whose values sum to
 * targetSum. Values may be negative and as large as 1e9, so path sums need 64 bits.
 *
 * NOTE
 * Count downward paths (parent toward child, not necessarily from the root) that sum to
 * target. Prefix map on the current root-to-node chain, undone on the way up. Values may be
 * negative, so do not prune by comparing to the target.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  root = [10, 5, -3, 3, 2, null, 11, 3, -2, null, 1], targetSum = 8
 *     Output: 3
 *
 *   Example 2
 *     Input:  root = [5, 4, 8, 11, null, 13, 4, 7, 2, null, null, 5, 1], targetSum = 22
 *     Output: 3
 *
 * CONSTRAINTS
 *   - 0 <= number of nodes <= 1000
 *   - -10^9 <= node.val <= 10^9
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
public class PathSumIII {
    public int pathSum(TreeNode root, int targetSum) {
        throw new UnsupportedOperationException("TODO");
    }
}
