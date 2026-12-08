package drill.p09_trees.s3_path;

import java.util.*;
import drill.common.*;

/*
 * Sum Root to Leaf Numbers  (Medium)
 * Pattern: Binary trees  >  Root-to-node paths
 *
 * PROBLEM
 * Every node holds a digit from 0 to 9. Each root-to-leaf path spells a number; for example
 * 1 -> 2 -> 3 spells 123. Return the total of all those numbers.
 *
 * HINT
 * Each root-to-leaf path is a decimal number. Sum those numbers. Pass the number built so
 * far; add it only when both children are null.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  root = [1, 2, 3]
 *     Output: 25
 *     Explanation: The paths spell 12 and 13, and 12 + 13 = 25.
 *
 *   Example 2
 *     Input:  root = [4, 9, 0, 5, 1]
 *     Output: 1026
 *
 * CONSTRAINTS
 *   - 1 <= number of nodes <= 1000
 *   - 0 <= node.val <= 9
 *   - depth <= 10, so the answer fits in an int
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
public class SumRootToLeafNumbers {
    public int sumNumbers(TreeNode root) {
        throw new UnsupportedOperationException("TODO");
    }
}
