package drill.p11_backtracking.s1_subsets;

import java.util.*;
import drill.common.*;

/*
 * Subsets  (Medium)
 * Pattern: Backtracking  >  Subsets and combinations
 *
 * PROBLEM
 * Given an array of distinct integers, return all of its subsets (the power set), including
 * the empty set and the full set. The result must not contain duplicate subsets, and it can
 * be in any order.
 *
 * HINT
 * All subsets of distinct ints. 2^n of them. Copy the path when you record it.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {1, 2, 3}
 *     Output: [{}, {1}, {2}, {3}, {1, 2}, {1, 3}, {2, 3}, {1, 2, 3}]  (any order)
 *     Explanation: 3 elements give 2^3 = 8 subsets.
 *
 *   Example 2
 *     Input:  nums = {0}
 *     Output: [{}, {0}]  (any order)
 *
 * CONSTRAINTS
 *   - 0 <= nums.length <= 10
 *   - -10 <= nums[i] <= 10
 *   - values are distinct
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
public class Subsets {
    public List<List<Integer>> subsets(int[] nums) {
        throw new UnsupportedOperationException("TODO");
    }
}
