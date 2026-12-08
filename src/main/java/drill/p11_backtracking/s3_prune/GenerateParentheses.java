package drill.p11_backtracking.s3_prune;

import java.util.*;
import drill.common.*;

/*
 * Generate Parentheses  (Medium)
 * Pattern: Backtracking  >  Pruned search
 *
 * PROBLEM
 * Return every well-formed string of n pairs of parentheses, in any order.
 *
 * NOTE
 * n pairs. A partial string is legal while closes never exceed opens and opens never exceed
 * n. Record only at length 2n.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  n = 3
 *     Output: ["((()))", "(()())", "(())()", "()(())", "()()()"]  (any order)
 *
 *   Example 2
 *     Input:  n = 1
 *     Output: ["()"]  (any order)
 *
 * CONSTRAINTS
 *   - 1 <= n <= 8
 *
 * Target: Catalan number of leaves
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * n exceeds about 12 for an n-queens-style search with no closed form. Say the bound.
 * Bitmasks on columns and diagonals are the same prune, faster.
 *   Which line of your code breaks?
 */
public class GenerateParentheses {
    public List<String> generateParenthesis(int n) {
        throw new UnsupportedOperationException("TODO");
    }
}
