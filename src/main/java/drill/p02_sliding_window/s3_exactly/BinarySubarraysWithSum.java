package drill.p02_sliding_window.s3_exactly;

import java.util.*;
import drill.common.*;

/*
 * Binary Subarrays With Sum  (Medium)
 * Pattern: Sliding window  >  Exactly k via atMost
 *
 * PROBLEM
 * You are given an array nums that contains only 0s and 1s, and an integer goal. Count the
 * non-empty contiguous subarrays whose sum is exactly goal.
 *
 * HINT
 * 0/1 array. Count subarrays whose sum is exactly goal.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {1, 0, 1, 0, 1}, goal = 2
 *     Output: 4
 *     Explanation: The four subarrays with sum 2 are [1,0,1] (starting at index 0),
 *     [1,0,1,0], [0,1,0,1] and [1,0,1] (starting at index 2).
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
