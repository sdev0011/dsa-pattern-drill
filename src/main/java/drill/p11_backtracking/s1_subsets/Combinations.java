package drill.p11_backtracking.s1_subsets;

import java.util.*;
import drill.common.*;

/*
 * Combinations  (Medium)
 * Pattern: Backtracking  >  Subsets and combinations
 *
 * PROBLEM
 * Given n and k, return every combination of k different numbers chosen from 1 to n. Order
 * inside a combination does not matter, and combinations can be returned in any order.
 *
 * HINT
 * All k-subsets of 1..n. Record only when the path length is k. Prune when the remaining
 * numbers cannot fill the path.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  n = 4, k = 2
 *     Output: [{1, 2}, {1, 3}, {1, 4}, {2, 3}, {2, 4}, {3, 4}]  (any order)
 *     Explanation: All 6 ways to choose 2 numbers from 1, 2, 3, 4.
 *
 *   Example 2
 *     Input:  n = 1, k = 1
 *     Output: [{1}]  (any order)
 *
 * CONSTRAINTS
 *   - 1 <= k <= n <= 20
 *
 * Target: O(k * C(n, k)) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * Order matters. Forward-only indexes will miss permutations. Switch to the used-array
 * template.
 *   Which line of your code breaks?
 */
public class Combinations {
    public List<List<Integer>> combine(int n, int k) {
        throw new UnsupportedOperationException("TODO");
    }
}
