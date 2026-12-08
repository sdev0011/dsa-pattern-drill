package drill.p09_trees.s3_path;

import java.util.*;
import drill.common.*;

/*
 * Pseudo-Palindromic Paths  (Medium)
 * Pattern: Binary trees  >  Root-to-node paths
 *
 * PROBLEM
 * Node values are digits 1 to 9. A root-to-leaf path is pseudo-palindromic if its values
 * can be rearranged into a palindrome, which means at most one value appears an odd number
 * of times.
 *
 * Return the number of pseudo-palindromic root-to-leaf paths.
 *
 * HINT
 * A root-to-leaf path is good when at most one node value has an odd count. A bitset of
 * parity (xor a mask 1 << val) is enough because values are 1..9. Check the leaf.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  root = [2, 3, 1, 3, 1, null, 1]
 *     Output: 2
 *     Explanation: The paths are 2-3-3, 2-3-1 and 2-1-1. 2-3-3 can become 3-2-3 and
 *     2-1-1 can become 1-2-1, but 2-3-1 cannot.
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
