package drill.p03_prefix.s1_hash;

import java.util.*;
import drill.common.*;

/*
 * Subarray Sum Equals K  (Medium)
 * Pattern: Prefix and difference  >  Prefix plus hashmap
 *
 * PROBLEM
 * Given an integer array nums (values may be negative) and an integer k, return the number
 * of contiguous non-empty subarrays whose elements add up to exactly k.
 *
 * HINT
 * Values may be negative. Count subarrays that sum to k.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {1, 1, 1}, k = 2
 *     Output: 2
 *     Explanation: [1,1] starting at index 0 and [1,1] starting at index 1 both sum to
 *     2.
 *
 *   Example 2
 *     Input:  nums = {1, 2, 3}, k = 3
 *     Output: 2
 *
 * CONSTRAINTS
 *   - 1 <= nums.length <= 2 * 10^4
 *   - -1000 <= nums[i] <= 1000
 *   - -10^7 <= k <= 10^7
 *
 * Target: O(n) time, O(n) memory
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
public class SubarraySumEqualsK {
    public int subarraySum(int[] nums, int k) {
        throw new UnsupportedOperationException("TODO");
    }
}
