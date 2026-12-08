package drill.p07_monotonic.s2_hist;

import java.util.*;
import drill.common.*;

/*
 * Sum of Subarray Ranges  (Medium)
 * Pattern: Monotonic stack and deque  >  Histogram rectangle
 *
 * PROBLEM
 * The range of a subarray is its largest element minus its smallest element. Given an
 * integer array nums, return the sum of the ranges of all contiguous subarrays. Aim for
 * O(n).
 *
 * HINT
 * For every subarray add (max - min). That is sum of subarray maxes minus sum of subarray
 * mins. Two monotonic passes, opposite comparisons.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {1, 2, 3}
 *     Output: 4
 *     Explanation: The ranges are [1]:0, [2]:0, [3]:0, [1,2]:1, [2,3]:1, [1,2,3]:2.
 *     Total 4.
 *
 *   Example 2
 *     Input:  nums = {1, 3, 3}
 *     Output: 4
 *
 * CONSTRAINTS
 *   - 1 <= nums.length <= 1000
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
 * The histogram is circular. A sentinel at the end is the wrong close. Run the linear
 * algorithm on a conceptual 2n copy and only accept rectangles that do not wrap past n, or
 * the area will use the same bar twice.
 *   Which line of your code breaks?
 */
public class SumOfSubarrayRanges {
    public long subArrayRanges(int[] nums) {
        throw new UnsupportedOperationException("TODO");
    }
}
