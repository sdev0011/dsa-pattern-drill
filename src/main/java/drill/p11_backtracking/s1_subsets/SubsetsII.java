package drill.p11_backtracking.s1_subsets;

import java.util.*;
import drill.common.*;

/*
 * Subsets II  (Medium)
 * Pattern: Backtracking  >  Subsets and combinations
 *
 * PROBLEM
 * Given an integer array that may contain duplicates, return all distinct subsets. Two
 * subsets are the same if they contain the same values the same number of times. Return
 * them in any order.
 *
 * HINT
 * The input may contain duplicates. The output must not. Sort, then skip a duplicate that
 * is not the first of its run at this level.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {1, 2, 2}
 *     Output: [{}, {1}, {1, 2}, {1, 2, 2}, {2}, {2, 2}]  (any order)
 *     Explanation: Choosing the first 2 or the second 2 gives the same subset [1, 2],
 *     so it is listed once.
 *
 *   Example 2
 *     Input:  nums = {0}
 *     Output: [{}, {0}]  (any order)
 *
 * CONSTRAINTS
 *   - 1 <= nums.length <= 10
 *   - -10 <= nums[i] <= 10
 *
 * Target: O(n * 2^n) time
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
public class SubsetsII {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        throw new UnsupportedOperationException("TODO");
    }
}
