package drill.p11_backtracking.s1_subsets;

import java.util.*;
import drill.common.*;

/*
 * Subsets II  (Medium)
 * Pattern: Backtracking  >  Subsets and combinations
 *
 * PROBLEM
 * Values may repeat. Return every distinct subset (as a multiset), in any order. No
 * duplicates.
 *
 * NOTE
 * The input may contain duplicates. The output must not. Sort, then skip a duplicate that
 * is not the first of its run at this level.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {1, 2, 2}
 *     Output: [{}, {1}, {1, 2}, {1, 2, 2}, {2}, {2, 2}]  (any order)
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
