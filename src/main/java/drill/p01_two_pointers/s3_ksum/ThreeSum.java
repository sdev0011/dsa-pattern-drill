package drill.p01_two_pointers.s3_ksum;

import java.util.*;
import drill.common.*;

/*
 * 3Sum  (Medium)
 * Pattern: Two pointers  >  k-sum after sorting
 *
 * PROBLEM
 * Given an integer array nums, return every triplet [nums[i], nums[j], nums[k]] such that
 * i, j and k are three different indexes and the three values add up to 0.
 *
 * The answer must not contain the same triplet twice (two triplets are the same if they
 * have the same three values). Triplets may be returned in any order, and the values inside
 * a triplet may be in any order.
 *
 * HINT
 * Ints may be negative. Return unique triplets that sum to 0.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {-1, 0, 1, 2, -1, -4}
 *     Output: [{-1, -1, 2}, {-1, 0, 1}]  (any order)
 *     Explanation: -1 + -1 + 2 = 0 and -1 + 0 + 1 = 0. The input has two -1s, but [-1,
 *     0, 1] is listed once.
 *
 *   Example 2
 *     Input:  nums = {0, 0, 0, 0}
 *     Output: [{0, 0, 0}]  (any order)
 *
 * CONSTRAINTS
 *   - 3 <= nums.length <= 3000
 *   - -10^5 <= nums[i] <= 10^5
 *
 * Target: O(n^2) time, O(1) extra besides the output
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
public class ThreeSum {
    public List<List<Integer>> threeSum(int[] nums) {
        throw new UnsupportedOperationException("TODO");
    }
}
