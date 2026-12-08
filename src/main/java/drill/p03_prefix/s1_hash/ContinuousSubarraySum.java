package drill.p03_prefix.s1_hash;

import java.util.*;
import drill.common.*;

/*
 * Continuous Subarray Sum  (Medium)
 * Pattern: Prefix and difference  >  Prefix plus hashmap
 *
 * PROBLEM
 * Values are >= 0, k >= 1. Return true if some subarray of length at least 2 has a sum that
 * is a multiple of k (0 counts as a multiple).
 *
 * NOTE
 * Is there a subarray of length at least 2 whose sum is a multiple of k? Store the first
 * index of each residue.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {23, 2, 4, 6, 7}, k = 6
 *     Output: true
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
