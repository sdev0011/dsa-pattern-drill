package drill.p03_prefix.s2_range;

import java.util.*;
import drill.common.*;

/*
 * Product of Array Except Self  (Medium)
 * Pattern: Prefix and difference  >  Built prefix for queries
 *
 * PROBLEM
 * Given an integer array nums, return an array out where out[i] is the product of every
 * element of nums except nums[i].
 *
 * Do not use division, and make it run in O(n) time. The products always fit in an int.
 * Arrays containing zeros must work too.
 *
 * HINT
 * No division. out[i] is the product of every element except a[i]. Zeros must work.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {1, 2, 3, 4}
 *     Output: {24, 12, 8, 6}
 *     Explanation: out[0] = 2 * 3 * 4 = 24, out[1] = 1 * 3 * 4 = 12, out[2] = 1 * 2 *
 *     4 = 8, out[3] = 1 * 2 * 3 = 6.
 *
 *   Example 2
 *     Input:  nums = {-1, 1, 0, -3, 3}
 *     Output: {0, 0, 9, 0, 0}
 *
 * CONSTRAINTS
 *   - 2 <= nums.length <= 10^5
 *   - -30 <= nums[i] <= 30
 *   - every prefix and suffix product fits in an int
 *
 * Target: O(n) time, O(1) extra besides the output
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * Updates arrive between queries. A flat prefix is stale after the first write. Say Fenwick
 * or segment tree, and stop.
 *   Which line of your code breaks?
 */
public class ProductOfArrayExceptSelf {
    public int[] productExceptSelf(int[] nums) {
        throw new UnsupportedOperationException("TODO");
    }
}
