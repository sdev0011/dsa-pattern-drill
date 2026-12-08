package drill.p02_sliding_window.s3_exactly;

import java.util.*;
import drill.common.*;

/*
 * Subarray Product Less Than K  (Medium)
 * Pattern: Sliding window  >  Exactly k via atMost
 *
 * Positive ints. Count subarrays with product < k. A single shrink is enough because the
 * product is monotonic as you move l. This one is not the subtraction form.
 *
 * CONTRACT
 * nums are positive. Count contiguous subarrays whose product is strictly less than k (k >=
 * 0).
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
