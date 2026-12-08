package drill.p03_prefix.s1_hash;

import java.util.*;
import drill.common.*;

/*
 * Continuous Subarray Sum  (Medium)
 * Pattern: Prefix and difference  >  Prefix plus hashmap
 *
 * PROBLEM
 * Given an array of non-negative integers nums and an integer k, return true if there is a
 * contiguous subarray of length at least 2 whose sum is a multiple of k. A sum of 0 counts
 * as a multiple of k.
 *
 * HINT
 * Is there a subarray of length at least 2 whose sum is a multiple of k? Store the first
 * index of each residue.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {23, 2, 4, 6, 7}, k = 6
 *     Output: true
 *     Explanation: [2, 4] has sum 6, which is a multiple of 6.
 *
 *   Example 2
 *     Input:  nums = {23, 2, 6, 4, 7}, k = 6
 *     Output: true
 *
 * CONSTRAINTS
 *   - 1 <= nums.length <= 10^5
 *   - 0 <= nums[i] <= 10^9
 *   - 1 <= k <= 2^31 - 1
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
public class ContinuousSubarraySum {
    public boolean checkSubarraySum(int[] nums, int k) {
        throw new UnsupportedOperationException("TODO");
    }
}
