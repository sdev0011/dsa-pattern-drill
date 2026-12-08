package drill.p07_monotonic.s1_next;

import java.util.*;
import drill.common.*;

/*
 * Next Greater Element II  (Medium)
 * Pattern: Monotonic stack and deque  >  Next greater or smaller
 *
 * PROBLEM
 * nums is circular. For each index return the next strictly greater value walking forward
 * (wrapping), or -1.
 *
 * NOTE
 * Circular array. Next strictly greater, or -1. Scan the array twice. Do not push indexes
 * from the second pass.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {1, 2, 1}
 *     Output: {2, -1, 2}
 *
 *   Example 2
 *     Input:  nums = {1, 2, 3, 4, 3}
 *     Output: {2, 3, 4, -1, 4}
 *
 * CONSTRAINTS
 *   - 1 <= nums.length <= 10^4
 *   - -10^9 <= nums[i] <= 10^9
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
public class NextGreaterElementII {
    public int[] nextGreaterElements(int[] nums) {
        throw new UnsupportedOperationException("TODO");
    }
}
