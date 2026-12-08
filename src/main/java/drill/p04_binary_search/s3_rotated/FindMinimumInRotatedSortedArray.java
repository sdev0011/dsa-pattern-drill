package drill.p04_binary_search.s3_rotated;

import java.util.*;
import drill.common.*;

/*
 * Find Minimum in Rotated Sorted Array  (Medium)
 * Pattern: Binary search  >  Rotated, peak, one-sided
 *
 * PROBLEM
 * Distinct values, sorted ascending then rotated at an unknown pivot (possibly not at all).
 * Return the minimum.
 *
 * NOTE
 * Distinct values, rotated once. Return the minimum. Compare mid with hi.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {3, 4, 5, 1, 2}
 *     Output: 1
 *
 *   Example 2
 *     Input:  nums = {4, 5, 6, 7, 0, 1, 2}
 *     Output: 0
 *
 * CONSTRAINTS
 *   - 1 <= nums.length <= 5000
 *   - -5000 <= nums[i] <= 5000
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
public class FindMinimumInRotatedSortedArray {
    public int findMin(int[] nums) {
        throw new UnsupportedOperationException("TODO");
    }
}
