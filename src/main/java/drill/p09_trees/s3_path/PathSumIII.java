package drill.p09_trees.s3_path;

import java.util.*;
import drill.common.*;

/*
 * Path Sum III  (Medium)
 * Pattern: Binary trees  >  Root-to-node paths
 *
 * Count downward paths (parent toward child, not necessarily from the root) that sum to
 * target. Prefix map on the current root-to-node chain, undone on the way up. Values may be
 * negative, so do not prune by comparing to the target.
 *
 * CONTRACT
 * Count downward paths (parent to child, starting and ending anywhere) whose values sum to
 * targetSum. Values may be negative and as large as 1e9, so path sums need 64 bits.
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
