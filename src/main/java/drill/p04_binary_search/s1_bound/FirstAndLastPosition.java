package drill.p04_binary_search.s1_bound;

import java.util.*;
import drill.common.*;

/*
 * Find First and Last Position  (Medium)
 * Pattern: Binary search  >  Boundary on an index
 *
 * PROBLEM
 * Given an array nums sorted in non-decreasing order (it may contain duplicates) and a
 * target, return {first, last}: the first and last index where target appears. If target is
 * absent, return {-1, -1}.
 *
 * Use binary search for both ends; do not find one copy and then scan outward.
 *
 * HINT
 * Sorted array with duplicates. Return the first and last index of target, or [-1, -1]. Two
 * bounds, not one scan outward from a random match.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {5, 7, 7, 8, 8, 10}, target = 8
 *     Output: {3, 4}
 *     Explanation: The 8s occupy indexes 3 and 4.
 *
 *   Example 2
 *     Input:  nums = {5, 7, 7, 8, 8, 10}, target = 6
 *     Output: {-1, -1}
 *
 * CONSTRAINTS
 *   - 0 <= nums.length <= 10^5
 *   - -10^9 <= nums[i], target <= 2^31 - 1
 *   - nums is sorted in non-decreasing order
 *
 * Target: O(log n) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * Equals are allowed on both sides of a rotation, so a[mid] == a[hi] no longer tells you
 * which half is sorted. That is the rotated subpattern, not this one.
 *   Which line of your code breaks?
 */
public class FirstAndLastPosition {
    public int[] searchRange(int[] nums, int target) {
        throw new UnsupportedOperationException("TODO");
    }
}
