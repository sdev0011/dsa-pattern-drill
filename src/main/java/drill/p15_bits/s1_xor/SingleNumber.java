package drill.p15_bits.s1_xor;

import java.util.*;
import drill.common.*;

/*
 * Single Number  (Easy)
 * Pattern: Bits  >  XOR cancellation
 *
 * PROBLEM
 * In the array nums every value appears exactly twice, except one value that appears once.
 * Return that value using O(n) time and O(1) extra memory.
 *
 * HINT
 * Every element appears twice except one. Return it. Constant extra memory, so a set is the
 * baseline you then replace.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {2, 2, 1}
 *     Output: 1
 *     Explanation: 2 appears twice and 1 appears once.
 *
 *   Example 2
 *     Input:  nums = {4, 1, 2, 1, 2}
 *     Output: 4
 *
 * CONSTRAINTS
 *   - 1 <= nums.length <= 3 * 10^4
 *   - -3 * 10^4 <= nums[i] <= 3 * 10^4
 *
 * Target: O(n) time, O(1) extra
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * Three outliers, or the repeated count is not constant. The split by one bit no longer
 * isolates them.
 *   Which line of your code breaks?
 */
public class SingleNumber {
    public int singleNumber(int[] nums) {
        throw new UnsupportedOperationException("TODO");
    }
}
