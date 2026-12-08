package drill.p07_monotonic.s3_deque;

import java.util.*;
import drill.common.*;

/*
 * Shortest Subarray with Sum at Least K  (Hard)
 * Pattern: Monotonic stack and deque  >  Monotonic deque
 *
 * PROBLEM
 * Given an integer array nums (values may be negative) and an integer k, return the length
 * of the shortest non-empty contiguous subarray whose sum is at least k. If there is none,
 * return -1.
 *
 * HINT
 * Values may be negative, so a shrink window is incorrect. Prefix plus an increasing deque.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {2, -1, 2}, k = 3
 *     Output: 3
 *     Explanation: No shorter piece reaches 3: 2 - 1 + 2 = 3 needs all three elements.
 *     Note that a negative value sits in the middle.
 *
 *   Example 2
 *     Input:  nums = {1, 2}, k = 4
 *     Output: -1
 *
 * CONSTRAINTS
 *   - 1 <= nums.length <= 10^5
 *   - -10^5 <= nums[i] <= 10^5
 *   - 1 <= k <= 10^9
 *
 * Target: O(n) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * Window sum at least k with positive values only. A deque is unnecessary; the shrink
 * window is simpler and you should say that.
 *   Which line of your code breaks?
 */
public class ShortestSubarraySumAtLeastK {
    public int shortestSubarray(int[] nums, int k) {
        throw new UnsupportedOperationException("TODO");
    }
}
