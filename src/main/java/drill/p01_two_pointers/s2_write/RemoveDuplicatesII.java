package drill.p01_two_pointers.s2_write;

import java.util.*;
import drill.common.*;

/*
 * Remove Duplicates II  (Medium)
 * Pattern: Two pointers  >  Read / write pointer
 *
 * PROBLEM
 * You are given an integer array nums sorted in non-decreasing order. Remove duplicates in
 * place so that each value appears at most twice, keeping the original order.
 *
 * Return k, the length of the result. The first k positions of nums must hold the result;
 * anything after position k does not matter. Use O(1) extra memory.
 *
 * HINT
 * Sorted array. Keep at most two copies of each value. The keep test compares against
 * a[write - 2].
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {1, 1, 1, 2, 2, 3}
 *     Output: 5, nums starts with {1, 1, 2, 2, 3}
 *     Explanation: The value 1 appears three times, so one copy is dropped. The result
 *     {1, 1, 2, 2, 3} has length 5.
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
