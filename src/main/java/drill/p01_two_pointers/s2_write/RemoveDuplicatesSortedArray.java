package drill.p01_two_pointers.s2_write;

import java.util.*;
import drill.common.*;

/*
 * Remove Duplicates from Sorted Array  (Easy)
 * Pattern: Two pointers  >  Read / write pointer
 *
 * PROBLEM
 * You are given an integer array nums sorted in non-decreasing order. Remove the duplicates
 * in place so that each distinct value appears only once, keeping the original order.
 *
 * Return k, the number of distinct values. The first k positions of nums must hold those
 * values in order; anything after position k does not matter.
 *
 * HINT
 * Sorted array. Keep one copy of each value. Return the new length.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {1, 1, 2}
 *     Output: 2, nums starts with {1, 2}
 *     Explanation: The distinct values are 1 and 2, so the method returns 2 and nums
 *     starts with {1, 2}.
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
