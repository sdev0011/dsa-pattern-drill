package drill.p15_bits.s1_xor;

import java.util.*;
import drill.common.*;

/*
 * Single Number II  (Medium)
 * Pattern: Bits  >  XOR cancellation
 *
 * PROBLEM
 * In the array nums every value appears exactly three times, except one value that appears
 * once. Return it in O(n) time with O(1) extra memory.
 *
 * HINT
 * Every element appears three times except one. Constant memory. The ones/twos bit
 * automaton, or a count per bit mod 3.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {2, 2, 3, 2}
 *     Output: 3
 *     Explanation: 2 appears three times and 3 appears once.
 *
 *   Example 2
 *     Input:  nums = {0, 1, 0, 1, 0, 1, 99}
 *     Output: 99
 *
 * CONSTRAINTS
 *   - 1 <= nums.length <= 3 * 10^4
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
 * Three outliers, or the repeated count is not constant. The split by one bit no longer
 * isolates them.
 *   Which line of your code breaks?
 */
public class SingleNumberII {
    public int singleNumber(int[] nums) {
        throw new UnsupportedOperationException("TODO");
    }
}
