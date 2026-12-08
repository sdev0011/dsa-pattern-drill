package drill.p01_two_pointers.s3_ksum;

import java.util.*;
import drill.common.*;

/*
 * Valid Triangle Number  (Medium)
 * Pattern: Two pointers  >  k-sum after sorting
 *
 * PROBLEM
 * Count index triplets i < j < k whose values can be triangle sides: every pair sums to
 * more than the third. Values are non-negative.
 *
 * NOTE
 * Count triplets that can be the sides of a triangle. Fix the largest side, then count
 * pairs in one inner scan.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {2, 2, 3, 4}
 *     Output: 3
 *
 *   Example 2
 *     Input:  nums = {4, 2, 3, 4}
 *     Output: 4
 *
 * CONSTRAINTS
 *   - 1 <= nums.length <= 1000
 *   - 0 <= nums[i] <= 1000
 *
 * Target: O(n^2) time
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
public class ValidTriangleNumber {
    public int triangleNumber(int[] nums) {
        throw new UnsupportedOperationException("TODO");
    }
}
