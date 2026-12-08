package drill.p07_monotonic.s1_next;

import java.util.*;
import drill.common.*;

/*
 * Sum of Subarray Minimums  (Medium)
 * Pattern: Monotonic stack and deque  >  Next greater or smaller
 *
 * PROBLEM
 * Given an array of integers arr, find the minimum of every contiguous subarray and return
 * the sum of all those minimums. Because the sum can be large, return it modulo
 * 1,000,000,007.
 *
 * When equal values tie for the minimum, each subarray must still be counted exactly once.
 *
 * HINT
 * Sum, over every subarray, of its minimum. Mod 1e9+7. Each index contributes a[i] times
 * the number of subarrays in which it is the chosen minimum. Settle the duplicate rule
 * before coding.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  arr = {3, 1, 2, 4}
 *     Output: 17
 *     Explanation: The subarray minimums are 3, 1, 2, 4, 1, 1, 2, 1, 1, 1, which add
 *     up to 17.
 *
 *   Example 2
 *     Input:  arr = {11, 81, 94, 43, 3}
 *     Output: 444
 *
 * CONSTRAINTS
 *   - 1 <= arr.length <= 3 * 10^4
 *   - 1 <= arr[i] <= 3 * 10^4
 *
 * Target: O(n) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * You need the sum of subarray minimums. The nearest strictly-smaller indexes on both sides
 * give the span where i is the minimum. Watch duplicates: one side strict, the other side
 * lenient, or you double-count equal mins.
 *   Which line of your code breaks?
 */
public class SumOfSubarrayMinimums {
    public int sumSubarrayMins(int[] arr) {
        throw new UnsupportedOperationException("TODO");
    }
}
