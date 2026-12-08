package drill.p07_monotonic.s3_deque;

import java.util.*;
import drill.common.*;

/*
 * Constrained Subsequence Sum  (Hard)
 * Pattern: Monotonic stack and deque  >  Monotonic deque
 *
 * PROBLEM
 * Given an integer array nums and an integer k, pick a non-empty subsequence (keep the
 * original order and skip any elements) such that every two neighbouring picks are at most
 * k indexes apart.
 *
 * Return the maximum possible sum.
 *
 * HINT
 * Like Jump Game VI with a stated k. If your solution sorts each window, stop and use the
 * deque.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {10, 2, -10, 5, 20}, k = 2
 *     Output: 37
 *     Explanation: Pick 10, 2, 5, 20 at indexes 0, 1, 3, 4. Neighbouring picks are at
 *     most 2 apart, and the sum is 37.
 *
 *   Example 2
 *     Input:  nums = {-1, -2, -3}, k = 1
 *     Output: -1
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
public class ConstrainedSubsequenceSum {
    public int constrainedSubsetSum(int[] nums, int k) {
        throw new UnsupportedOperationException("TODO");
    }
}
