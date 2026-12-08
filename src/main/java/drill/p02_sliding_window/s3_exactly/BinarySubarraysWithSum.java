package drill.p02_sliding_window.s3_exactly;

import java.util.*;
import drill.common.*;

/*
 * Binary Subarrays With Sum  (Medium)
 * Pattern: Sliding window  >  Exactly k via atMost
 *
 * PROBLEM
 * nums holds only 0 and 1. Count contiguous subarrays whose sum is exactly goal (goal >=
 * 0).
 *
 * NOTE
 * 0/1 array. Count subarrays whose sum is exactly goal.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {1, 0, 1, 0, 1}, goal = 2
 *     Output: 4
 *
 *   Example 2
 *     Input:  nums = {0, 0, 0, 0, 0}, goal = 0
 *     Output: 15
 *
 * CONSTRAINTS
 *   - 1 <= nums.length <= 3 * 10^4
 *   - nums[i] is 0 or 1
 *   - 0 <= goal <= nums.length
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
public class BinarySubarraysWithSum {
    public int numSubarraysWithSum(int[] nums, int goal) {
        throw new UnsupportedOperationException("TODO");
    }
}
