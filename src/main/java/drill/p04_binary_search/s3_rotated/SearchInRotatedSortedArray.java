package drill.p04_binary_search.s3_rotated;

import java.util.*;
import drill.common.*;

/*
 * Search in Rotated Sorted Array  (Medium)
 * Pattern: Binary search  >  Rotated, peak, one-sided
 *
 * PROBLEM
 * Distinct values, sorted then rotated. Return the index of target or -1, in O(log n).
 *
 * NOTE
 * Distinct values. Return the index of target or -1. Find the pivot, then search the side
 * whose range contains target. One loop that decides which half is sorted is the same idea.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {4, 5, 6, 7, 0, 1, 2}, target = 0
 *     Output: 4
 *
 *   Example 2
 *     Input:  nums = {4, 5, 6, 7, 0, 1, 2}, target = 3
 *     Output: -1
 *
 * CONSTRAINTS
 *   - 1 <= nums.length <= 5000
 *   - -10^4 <= nums[i], target <= 10^4
 *   - values are distinct
 *
 * Target: O(log n) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * Two rotations, or an unsorted array that merely has a local peak. The half-selection
 * proof is gone.
 *   Which line of your code breaks?
 */
public class SearchInRotatedSortedArray {
    public int search(int[] nums, int target) {
        throw new UnsupportedOperationException("TODO");
    }
}
