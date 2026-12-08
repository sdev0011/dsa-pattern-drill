package drill.p15_bits.s2_mask;

import java.util.*;
import drill.common.*;

/*
 * Subsets, bitmask build  (Medium)
 * Pattern: Bits  >  Bitmasks
 *
 * PROBLEM
 * Given an array of distinct integers (at most 20 of them), return all subsets. Build them
 * by counting a bitmask from 0 to 2^n - 1, where bit i says whether nums[i] is in the
 * subset. Do not use recursion.
 *
 * HINT
 * Build all subsets by iterating masks, as a second implementation next to the recursive
 * one. The order will differ. The set of answers will not.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {1, 2, 3}
 *     Output: [{}, {1}, {2}, {3}, {1, 2}, {1, 3}, {2, 3}, {1, 2, 3}]  (any order)
 *     Explanation: Mask 0b101 means nums[0] and nums[2], which is {1, 3}. The 8 masks
 *     give the 8 subsets.
 *
 *   Example 2
 *     Input:  nums = {}
 *     Output: [{}]  (any order)
 *
 * CONSTRAINTS
 *   - 0 <= nums.length <= 20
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
 * n is 40. A mask of visited items is impossible. Say the bound and look for a different
 * state (meet in the middle splits 40 into two 20s).
 *   Which line of your code breaks?
 */
public class SubsetsBitmask {
    public List<List<Integer>> subsets(int[] nums) {
        throw new UnsupportedOperationException("TODO");
    }
}
