package drill.p07_monotonic.s3_deque;

import java.util.*;
import drill.common.*;

/*
 * Shortest Subarray with Sum at Least K  (Hard)
 * Pattern: Monotonic stack and deque  >  Monotonic deque
 *
 * PROBLEM
 * Values may be negative, k >= 1. Return the length of the shortest non-empty subarray with
 * sum >= k, or -1.
 *
 * NOTE
 * Values may be negative, so a shrink window is incorrect. Prefix plus an increasing deque.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {1}, k = 1
 *     Output: 1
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
