package drill.p09_trees.s3_path;

import java.util.*;
import drill.common.*;

/*
 * Pseudo-Palindromic Paths  (Medium)
 * Pattern: Binary trees  >  Root-to-node paths
 *
 * A root-to-leaf path is good when at most one node value has an odd count. A bitset of
 * parity (xor a mask 1 << val) is enough because values are 1..9. Check the leaf.
 *
 * CONTRACT
 * Values are 1-9. A root-to-leaf path is pseudo-palindromic if its values can be rearranged
 * into a palindrome (at most one value has an odd count). Count such paths.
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
