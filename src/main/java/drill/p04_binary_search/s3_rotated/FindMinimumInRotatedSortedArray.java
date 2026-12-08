package drill.p04_binary_search.s3_rotated;

import java.util.*;
import drill.common.*;

/*
 * Find Minimum in Rotated Sorted Array  (Medium)
 * Pattern: Binary search  >  Rotated, peak, one-sided
 *
 * PROBLEM
 * A sorted array of distinct integers was rotated: some prefix was moved to the end (for
 * example [0,1,2,4,5,6,7] became [4,5,6,7,0,1,2]). It might also not be rotated at all.
 *
 * Return the minimum value in O(log n).
 *
 * HINT
 * Distinct values, rotated once. Return the minimum. Compare mid with hi.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {3, 4, 5, 1, 2}
 *     Output: 1
 *     Explanation: The array is [1,2,3,4,5] rotated, so the minimum is 1.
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
