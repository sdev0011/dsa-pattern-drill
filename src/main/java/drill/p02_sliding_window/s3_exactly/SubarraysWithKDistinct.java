package drill.p02_sliding_window.s3_exactly;

import java.util.*;
import drill.common.*;

/*
 * Subarrays with K Different Integers  (Hard)
 * Pattern: Sliding window  >  Exactly k via atMost
 *
 * PROBLEM
 * Given an integer array nums and an integer k, count the contiguous subarrays that contain
 * exactly k different values. A "good" subarray here can be any length, as long as the
 * number of distinct values in it is exactly k.
 *
 * HINT
 * Count subarrays with exactly k distinct integers. Use the subtraction. n can be 1e5.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {1, 2, 1, 2, 3}, k = 2
 *     Output: 7
 *     Explanation: The 7 subarrays with exactly two distinct values are [1,2], [2,1],
 *     [1,2], [2,3], [1,2,1], [2,1,2] and [1,2,1,2].
 *
 *   Example 2
 *     Input:  nums = {1, 2, 1, 3, 4}, k = 3
 *     Output: 3
 *
 * CONSTRAINTS
 *   - 1 <= nums.length <= 2 * 10^4
 *   - 1 <= nums[i] <= nums.length
 *   - 1 <= k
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
public class SubarraysWithKDistinct {
    public int subarraysWithKDistinct(int[] nums, int k) {
        throw new UnsupportedOperationException("TODO");
    }
}
