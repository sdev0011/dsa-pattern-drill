package drill.p09_trees.s3_path;

import java.util.*;
import drill.common.*;

/*
 * Pseudo-Palindromic Paths  (Medium)
 * Pattern: Binary trees  >  Root-to-node paths
 *
 * PROBLEM
 * Values are 1-9. A root-to-leaf path is pseudo-palindromic if its values can be rearranged
 * into a palindrome (at most one value has an odd count). Count such paths.
 *
 * NOTE
 * A root-to-leaf path is good when at most one node value has an odd count. A bitset of
 * parity (xor a mask 1 << val) is enough because values are 1..9. Check the leaf.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  root = [2, 3, 1, 3, 1, null, 1]
 *     Output: 2
 *
 *   Example 2
 *     Input:  root = [2, 1, 1, 1, 3, null, null, null, null, null, 1]
 *     Output: 1
 *
 * CONSTRAINTS
 *   - 1 <= number of nodes <= 10^5
 *   - 1 <= node.val <= 9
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
public class PseudoPalindromicPaths {
    public int pseudoPalindromicPaths(TreeNode root) {
        throw new UnsupportedOperationException("TODO");
    }
}
