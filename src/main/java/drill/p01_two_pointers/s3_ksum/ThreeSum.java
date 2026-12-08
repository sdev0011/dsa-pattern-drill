package drill.p01_two_pointers.s3_ksum;

import java.util.*;
import drill.common.*;

/*
 * 3Sum  (Medium)
 * Pattern: Two pointers  >  k-sum after sorting
 *
 * PROBLEM
 * Return every unique triplet [a, b, c] of values (from distinct indexes) with a + b + c ==
 * 0. Triplets and the values inside each triplet may be in any order. No duplicate
 * triplets.
 *
 * NOTE
 * Ints may be negative. Return unique triplets that sum to 0.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {-1, 0, 1, 2, -1, -4}
 *     Output: [{-1, -1, 2}, {-1, 0, 1}]  (any order)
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
