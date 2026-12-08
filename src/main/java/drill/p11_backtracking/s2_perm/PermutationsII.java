package drill.p11_backtracking.s2_perm;

import java.util.*;
import drill.common.*;

/*
 * Permutations II  (Medium)
 * Pattern: Backtracking  >  Permutations
 *
 * PROBLEM
 * Given an array that may contain duplicates, return every distinct ordering of its
 * elements, in any order. No ordering may appear twice.
 *
 * HINT
 * Input may contain duplicates. Sort, then apply the used[i - 1] skip. Compare your count
 * with n! / (f1! f2! ...) on one case.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {1, 1, 2}
 *     Output: [{1, 1, 2}, {1, 2, 1}, {2, 1, 1}]  (any order)
 *     Explanation: With two 1s there are only 3! / 2! = 3 distinct orderings.
 *
 *   Example 2
 *     Input:  nums = {2, 2, 1, 1}
 *     Output: [{1, 1, 2, 2}, {1, 2, 1, 2}, {1, 2, 2, 1}, {2, 1, 1, 2}, {2, 1, 2, 1}, {2, 2, 1, 1}]  (any order)
 *
 * CONSTRAINTS
 *   - 1 <= nums.length <= 8
 *   - -10 <= nums[i] <= 10
 *
 * Target: O(n * n!) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * You only need the next permutation in lexicographic order, not all of them. That is an
 * in-place pivot swap, not a search tree.
 *   Which line of your code breaks?
 */
public class PermutationsII {
    public List<List<Integer>> permuteUnique(int[] nums) {
        throw new UnsupportedOperationException("TODO");
    }
}
