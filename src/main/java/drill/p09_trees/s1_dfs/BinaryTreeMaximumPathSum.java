package drill.p09_trees.s1_dfs;

import java.util.*;
import drill.common.*;

/*
 * Binary Tree Maximum Path Sum  (Hard)
 * Pattern: Binary trees  >  DFS return plus global
 *
 * A path may start and end anywhere. Negative children are refused. The bend is global; the
 * return is one chain. An all-negative tree must still return the largest node.
 *
 * CONTRACT
 * A path is any sequence of nodes connected by edges, each node used once, at least one
 * node. It may start and end anywhere. Return the maximum path sum. Values may be negative.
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
