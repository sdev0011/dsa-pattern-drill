package drill.p04_binary_search.s1_bound;

import java.util.*;
import drill.common.*;

/*
 * Search Insert Position  (Easy)
 * Pattern: Binary search  >  Boundary on an index
 *
 * PROBLEM
 * Given a sorted array of distinct integers nums and a target, return the index of target
 * if it is present. Otherwise return the index where it would be inserted to keep the array
 * sorted. The solution must run in O(log n).
 *
 * HINT
 * Sorted array. Return the index of target or the index where it should be inserted. That
 * is the lower bound.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {1, 3, 5, 6}, target = 5
 *     Output: 2
 *     Explanation: 5 is at index 2.
 *
 *   Example 2
 *     Input:  nums = {1, 3, 5, 6}, target = 2
 *     Output: 1
 *
 * CONSTRAINTS
 *   - 1 <= nums.length <= 10^4
 *   - -10^4 <= nums[i], target <= 10^4
 *   - nums is sorted ascending with distinct values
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
public class SearchInsertPosition {
    public int searchInsert(int[] nums, int target) {
        throw new UnsupportedOperationException("TODO");
    }
}
