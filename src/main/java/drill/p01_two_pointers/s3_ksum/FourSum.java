package drill.p01_two_pointers.s3_ksum;

import java.util.*;
import drill.common.*;

/*
 * 4Sum  (Medium)
 * Pattern: Two pointers  >  k-sum after sorting
 *
 * PROBLEM
 * Given an integer array nums and an integer target, return every unique quadruplet
 * [nums[a], nums[b], nums[c], nums[d]] with a, b, c, d all different and the four values
 * summing to target.
 *
 * No quadruplet may appear twice. Return them in any order. Values can be as large as 10^9,
 * so the sum of four of them does not fit in an int: add them as long.
 *
 * HINT
 * Unique quadruplets that sum to target. One extra outer loop around 3Sum. Skip duplicates
 * on every index.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {1, 0, -1, 0, -2, 2}, target = 0
 *     Output: [{-2, -1, 1, 2}, {-2, 0, 0, 2}, {-1, 0, 0, 1}]  (any order)
 *     Explanation: The three distinct groups of four values that sum to 0 are {-2, -1,
 *     1, 2}, {-2, 0, 0, 2} and {-1, 0, 0, 1}.
 *
 *   Example 2
 *     Input:  nums = {2, 2, 2, 2, 2}, target = 8
 *     Output: [{2, 2, 2, 2}]  (any order)
 *
 * CONSTRAINTS
 *   - 1 <= nums.length <= 200
 *   - -10^9 <= nums[i] <= 10^9
 *   - -10^9 <= target <= 10^9
 *
 * Target: O(n^3) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * Count pairs with sum less than target instead of listing them. The inner loop becomes a
 * count of (r - l), then you move only one side.
 *   Which line of your code breaks?
 */
public class FourSum {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        throw new UnsupportedOperationException("TODO");
    }
}
