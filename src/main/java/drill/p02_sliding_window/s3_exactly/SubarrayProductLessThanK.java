package drill.p02_sliding_window.s3_exactly;

import java.util.*;
import drill.common.*;

/*
 * Subarray Product Less Than K  (Medium)
 * Pattern: Sliding window  >  Exactly k via atMost
 *
 * PROBLEM
 * nums are positive. Count contiguous subarrays whose product is strictly less than k (k >=
 * 0).
 *
 * NOTE
 * Positive ints. Count subarrays with product < k. A single shrink is enough because the
 * product is monotonic as you move l. This one is not the subtraction form.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {10, 5, 2, 6}, k = 100
 *     Output: 8
 *
 *   Example 2
 *     Input:  nums = {1, 2, 3}, k = 0
 *     Output: 0
 *
 * CONSTRAINTS
 *   - 1 <= nums.length <= 3 * 10^4
 *   - 1 <= nums[i] <= 1000
 *   - 0 <= k <= 10^6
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
public class SubarrayProductLessThanK {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        throw new UnsupportedOperationException("TODO");
    }
}
