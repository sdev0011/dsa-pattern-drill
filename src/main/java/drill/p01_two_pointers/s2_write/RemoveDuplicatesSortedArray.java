package drill.p01_two_pointers.s2_write;

import java.util.*;
import drill.common.*;

/*
 * Remove Duplicates from Sorted Array  (Easy)
 * Pattern: Two pointers  >  Read / write pointer
 *
 * PROBLEM
 * nums is sorted ascending, length >= 1. Keep one copy of each value, in order, in
 * nums[0..k). Return k.
 *
 * NOTE
 * Sorted array. Keep one copy of each value. Return the new length.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {1, 1, 2}
 *     Output: 2, nums starts with {1, 2}
 *
 *   Example 2
 *     Input:  nums = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4}
 *     Output: 5, nums starts with {0, 1, 2, 3, 4}
 *
 * CONSTRAINTS
 *   - 1 <= nums.length <= 3 * 10^4
 *   - -100 <= nums[i] <= 100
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
public class RemoveDuplicatesSortedArray {
    public int removeDuplicates(int[] nums) {
        throw new UnsupportedOperationException("TODO");
    }
}
