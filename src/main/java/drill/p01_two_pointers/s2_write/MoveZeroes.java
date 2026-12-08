package drill.p01_two_pointers.s2_write;

import java.util.*;
import drill.common.*;

/*
 * Move Zeroes  (Easy)
 * Pattern: Two pointers  >  Read / write pointer
 *
 * PROBLEM
 * Given an integer array nums, move every 0 to the end of the array while keeping the
 * relative order of the non-zero values.
 *
 * You must do this in place, without making a copy of the array. The method returns
 * nothing; the tests look at nums afterwards.
 *
 * HINT
 * Push zeros to the end. Non-zeros stay in order. In place.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {0, 1, 0, 3, 12}
 *     After:  nums = {1, 3, 12, 0, 0}
 *     Explanation: The non-zero values 1, 3, 12 keep their order at the front, and the
 *     two zeros go to the end.
 *
 *   Example 2
 *     Input:  nums = {0}
 *     After:  nums = {0}
 *
 * CONSTRAINTS
 *   - 1 <= nums.length <= 10^4
 *   - -2^31 <= nums[i] <= 2^31 - 1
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
public class MoveZeroes {
    public void moveZeroes(int[] nums) {
        throw new UnsupportedOperationException("TODO");
    }
}
