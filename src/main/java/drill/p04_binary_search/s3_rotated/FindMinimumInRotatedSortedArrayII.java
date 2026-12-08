package drill.p04_binary_search.s3_rotated;

import java.util.*;
import drill.common.*;

/*
 * Find Minimum in Rotated Sorted Array II  (Hard)
 * Pattern: Binary search  >  Rotated, peak, one-sided
 *
 * PROBLEM
 * Same as Find Minimum in Rotated Sorted Array, but the array may contain duplicate values.
 * Return the minimum value.
 *
 * With duplicates, the worst case (for example all values equal) cannot do better than
 * O(n). Say that out loud in an interview.
 *
 * HINT
 * Duplicates allowed. When a[mid] == a[hi], you cannot pick a side. Shrink hi. State the
 * worst-case complexity out loud.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {1, 3, 5}
 *     Output: 1
 *     Explanation: The array is not rotated, so the minimum is the first element, 1.
 *
 *   Example 2
 *     Input:  nums = {2, 2, 2, 0, 1}
 *     Output: 0
 *
 * CONSTRAINTS
 *   - 1 <= nums.length <= 5000
 *   - -5000 <= nums[i] <= 5000
 *
 * Target: O(log n) typical, O(n) worst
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
public class FindMinimumInRotatedSortedArrayII {
    public int findMin(int[] nums) {
        throw new UnsupportedOperationException("TODO");
    }
}
