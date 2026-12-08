package drill.p02_sliding_window.s1_fixed;

import java.util.*;
import drill.common.*;

/*
 * Maximum Average Subarray I  (Easy)
 * Pattern: Sliding window  >  Fixed length
 *
 * PROBLEM
 * Return the maximum average over every contiguous subarray of length exactly k. 1 <= k <=
 * n.
 *
 * NOTE
 * Fixed window k. Maximum average is maximum sum; do not recompute the average from
 * scratch.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {1, 12, -5, -6, 50, 3}, k = 4
 *     Output: 12.75
 *
 *   Example 2
 *     Input:  nums = {5}, k = 1
 *     Output: 5.0
 *
 * CONSTRAINTS
 *   - 1 <= k <= nums.length <= 10^5
 *   - -10^4 <= nums[i] <= 10^4
 *
 * Target: O(n) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * k is no longer fixed. Switch to the shrink template. Do not keep a deque unless the
 * question asks for the max inside every window.
 *   Which line of your code breaks?
 */
public class MaximumAverageSubarray {
    public double findMaxAverage(int[] nums, int k) {
        throw new UnsupportedOperationException("TODO");
    }
}
