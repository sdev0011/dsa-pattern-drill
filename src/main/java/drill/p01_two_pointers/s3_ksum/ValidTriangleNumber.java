package drill.p01_two_pointers.s3_ksum;

import java.util.*;
import drill.common.*;

/*
 * Valid Triangle Number  (Medium)
 * Pattern: Two pointers  >  k-sum after sorting
 *
 * PROBLEM
 * Given an array nums of non-negative integers, count how many triplets of indexes i < j <
 * k could be the side lengths of a triangle.
 *
 * Three lengths form a triangle only if every pair of them adds up to more than the third.
 * Once the three are sorted as a <= b <= c, it is enough to check a + b > c.
 *
 * HINT
 * Count triplets that can be the sides of a triangle. Fix the largest side, then count
 * pairs in one inner scan.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {2, 2, 3, 4}
 *     Output: 3
 *     Explanation: The valid triplets are (2, 3, 4) using the first 2, (2, 3, 4) using
 *     the second 2, and (2, 2, 3). (2, 2, 4) fails because 2 + 2 is not more than 4.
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
