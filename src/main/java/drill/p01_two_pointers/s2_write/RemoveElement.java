package drill.p01_two_pointers.s2_write;

import java.util.*;
import drill.common.*;

/*
 * Remove Element  (Easy)
 * Pattern: Two pointers  >  Read / write pointer
 *
 * PROBLEM
 * Remove every copy of val in place. Return k, the count of kept values. nums[0..k) must
 * hold the kept values in any order; what is after k does not matter.
 *
 * NOTE
 * Delete every copy of val in place. Return the new length. Order of kept values may
 * change; the write pointer still works.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {3, 2, 2, 3}, val = 3
 *     Output: 2, and nums starts with {2, 2}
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
