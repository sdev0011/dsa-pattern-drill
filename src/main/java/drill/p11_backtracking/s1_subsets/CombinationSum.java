package drill.p11_backtracking.s1_subsets;

import java.util.*;
import drill.common.*;

/*
 * Combination Sum  (Medium)
 * Pattern: Backtracking  >  Subsets and combinations
 *
 * PROBLEM
 * Given an array of distinct positive integers candidates and a target, return every
 * distinct combination of candidates that adds up to target. The same candidate may be used
 * any number of times. Two combinations are the same if they use the same numbers the same
 * number of times.
 *
 * HINT
 * Candidates may be reused. Same subset shape, but the recursive call starts at j, not j +
 * 1. Sort if you also have to unique the answer (Combination Sum II forbids reuse and has
 * duplicates).
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  candidates = {2, 3, 6, 7}, target = 7
 *     Output: [{2, 2, 3}, {7}]  (any order)
 *     Explanation: 2 + 2 + 3 = 7 and 7 = 7. No other combination of 2, 3, 6, 7 adds up
 *     to 7.
 *
 *   Example 2
 *     Input:  candidates = {2, 3, 5}, target = 8
 *     Output: [{2, 2, 2, 2}, {2, 3, 3}, {3, 5}]  (any order)
 *
 * CONSTRAINTS
 *   - 1 <= candidates.length <= 30
 *   - 2 <= candidates[i] <= 40, all distinct
 *   - 1 <= target <= 40
 *
 * Target: O(2^(t/min)) typical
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
public class CombinationSum {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        throw new UnsupportedOperationException("TODO");
    }
}
