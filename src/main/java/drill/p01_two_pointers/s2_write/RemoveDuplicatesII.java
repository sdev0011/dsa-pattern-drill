package drill.p01_two_pointers.s2_write;

import java.util.*;
import drill.common.*;

/*
 * Remove Duplicates II  (Medium)
 * Pattern: Two pointers  >  Read / write pointer
 *
 * PROBLEM
 * nums is sorted ascending. Keep at most two copies of each value, in order, in nums[0..k).
 * Return k.
 *
 * NOTE
 * Sorted array. Keep at most two copies of each value. The keep test compares against
 * a[write - 2].
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {1, 1, 1, 2, 2, 3}
 *     Output: 5, nums starts with {1, 1, 2, 2, 3}
 *
 *   Example 2
 *     Input:  nums = {0, 0, 1, 1, 1, 1, 2, 3, 3}
 *     Output: 7, nums starts with {0, 0, 1, 1, 2, 3, 3}
 *
 * CONSTRAINTS
 *   - 1 <= nums.length <= 3 * 10^4
 *   - -10^4 <= nums[i] <= 10^4
 *   - nums is sorted in non-decreasing order
 *
 * Target: O(n) time, O(1) extra
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * Require the kept elements to preserve order. A swap-from-both-ends partition breaks that;
 * this template does not.
 *   Which line of your code breaks?
 */
public class RemoveDuplicatesII {
    public int removeDuplicates(int[] nums) {
        throw new UnsupportedOperationException("TODO");
    }
}
