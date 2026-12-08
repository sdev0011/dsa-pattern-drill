package drill.p07_monotonic.s3_deque;

import java.util.*;
import drill.common.*;

/*
 * Sliding Window Maximum  (Hard)
 * Pattern: Monotonic stack and deque  >  Monotonic deque
 *
 * PROBLEM
 * Return the maximum of every window of length k, left to right. O(n).
 *
 * NOTE
 * Max of every window of size k. A heap is O(n log k) and acceptable only as a baseline you
 * then replace.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {1, 3, -1, -3, 5, 3, 6, 7}, k = 3
 *     Output: {3, 3, 5, 5, 6, 7}
 *
 *   Example 2
 *     Input:  nums = {1}, k = 1
 *     Output: {1}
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
 * Window sum at least k with positive values only. A deque is unnecessary; the shrink
 * window is simpler and you should say that.
 *   Which line of your code breaks?
 */
public class SlidingWindowMaximum {
    public int[] maxSlidingWindow(int[] nums, int k) {
        throw new UnsupportedOperationException("TODO");
    }
}
