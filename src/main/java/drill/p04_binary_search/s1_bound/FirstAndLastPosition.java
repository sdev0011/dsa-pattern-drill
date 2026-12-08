package drill.p04_binary_search.s1_bound;

import java.util.*;
import drill.common.*;

/*
 * Find First and Last Position  (Medium)
 * Pattern: Binary search  >  Boundary on an index
 *
 * PROBLEM
 * nums is sorted ascending and may contain duplicates. Return {first, last} index of
 * target, or {-1, -1}.
 *
 * NOTE
 * Sorted array with duplicates. Return the first and last index of target, or [-1, -1]. Two
 * bounds, not one scan outward from a random match.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {5, 7, 7, 8, 8, 10}, target = 8
 *     Output: {3, 4}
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
