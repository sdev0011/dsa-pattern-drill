package drill.p03_prefix.s1_hash;

import java.util.*;
import drill.common.*;

/*
 * Subarray Sums Divisible by K  (Medium)
 * Pattern: Prefix and difference  >  Prefix plus hashmap
 *
 * PROBLEM
 * Given an integer array nums (values may be negative) and an integer k, return the number
 * of non-empty contiguous subarrays whose sum is divisible by k.
 *
 * HINT
 * Count subarrays whose sum is divisible by k. Normalize a negative remainder before using
 * it as a key.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {4, 5, 0, -2, -3, 1}, k = 5
 *     Output: 7
 *     Explanation: The 7 subarrays are [4,5,0,-2,-3,1], [5], [5,0], [5,0,-2,-3], [0],
 *     [0,-2,-3] and [-2,-3].
 *
 *   Example 2
 *     Input:  nums = {5}, k = 9
 *     Output: 0
 *
 * CONSTRAINTS
 *   - 1 <= nums.length <= 3 * 10^4
 *   - -10^4 <= nums[i] <= 10^4
 *   - 2 <= k <= 10^4
 *
 * Target: O(n) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * All values are positive and you want the shortest subarray with sum >= k. Drop the map;
 * use a shrink window.
 *   Which line of your code breaks?
 */
public class SubarraySumsDivisibleByK {
    public int subarraysDivByK(int[] nums, int k) {
        throw new UnsupportedOperationException("TODO");
    }
}
