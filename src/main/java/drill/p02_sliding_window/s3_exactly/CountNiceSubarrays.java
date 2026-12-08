package drill.p02_sliding_window.s3_exactly;

import java.util.*;
import drill.common.*;

/*
 * Count Number of Nice Subarrays  (Medium)
 * Pattern: Sliding window  >  Exactly k via atMost
 *
 * PROBLEM
 * Given an integer array nums and an integer k, count the contiguous subarrays that contain
 * exactly k odd numbers.
 *
 * HINT
 * Count subarrays with exactly k odd numbers. Map the array to 0/1 first.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {1, 1, 2, 1, 1}, k = 3
 *     Output: 2
 *     Explanation: Only [1,1,2,1] and [1,2,1,1] contain exactly three odd numbers.
 *
 *   Example 2
 *     Input:  nums = {2, 4, 6}, k = 1
 *     Output: 0
 *
 * CONSTRAINTS
 *   - 1 <= nums.length <= 5 * 10^4
 *   - 1 <= nums[i] <= 10^5
 *   - 1 <= k <= nums.length
 *
 * Target: O(n) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * Ask for the longest window with exactly k distinct, not the count. The subtraction no
 * longer applies; shrink while distinct > k and only record when distinct == k.
 *   Which line of your code breaks?
 */
public class CountNiceSubarrays {
    public int numberOfSubarrays(int[] nums, int k) {
        throw new UnsupportedOperationException("TODO");
    }
}
