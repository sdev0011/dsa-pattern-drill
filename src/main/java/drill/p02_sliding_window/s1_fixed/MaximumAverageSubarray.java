package drill.p02_sliding_window.s1_fixed;

import java.util.*;
import drill.common.*;

/*
 * Maximum Average Subarray I  (Easy)
 * Pattern: Sliding window  >  Fixed length
 *
 * PROBLEM
 * You are given an integer array nums and an integer k. Look at every contiguous subarray
 * of exactly k elements.
 *
 * Return the largest average among them. Answers within 1e-9 of the expected value are
 * accepted.
 *
 * HINT
 * Fixed window k. Maximum average is maximum sum; do not recompute the average from
 * scratch.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {1, 12, -5, -6, 50, 3}, k = 4
 *     Output: 12.75
 *     Explanation: The window {12, -5, -6, 50} has sum 51 and average 51 / 4 = 12.75.
 *     No other window of length 4 does better.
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
