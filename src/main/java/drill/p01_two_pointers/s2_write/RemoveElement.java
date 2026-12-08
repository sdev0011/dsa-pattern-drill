package drill.p01_two_pointers.s2_write;

import java.util.*;
import drill.common.*;

/*
 * Remove Element  (Easy)
 * Pattern: Two pointers  >  Read / write pointer
 *
 * PROBLEM
 * Given an integer array nums and a value val, remove every occurrence of val in place.
 * Return k, the number of elements that are not equal to val.
 *
 * After the call, the first k positions of nums must hold exactly the kept values, in any
 * order. Whatever is left in positions k and later does not matter. Do not allocate another
 * array.
 *
 * HINT
 * Delete every copy of val in place. Return the new length. Order of kept values may
 * change; the write pointer still works.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {3, 2, 2, 3}, val = 3
 *     Output: 2, and nums starts with {2, 2}
 *     Explanation: Both 3s are removed, leaving two 2s. The method returns 2, and
 *     nums[0..2) is {2, 2}.
 *
 *   Example 2
 *     Input:  nums = {0, 1, 2, 2, 3, 0, 4, 2}, val = 2
 *     Output: 5, and the first five are 0, 1, 4, 0, 3 in any order
 *
 * CONSTRAINTS
 *   - 0 <= nums.length <= 100
 *   - 0 <= nums[i] <= 50
 *   - 0 <= val <= 100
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
public class RemoveElement {
    public int removeElement(int[] nums, int val) {
        throw new UnsupportedOperationException("TODO");
    }
}
