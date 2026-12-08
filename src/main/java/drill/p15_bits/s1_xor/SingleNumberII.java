package drill.p15_bits.s1_xor;

import java.util.*;
import drill.common.*;

/*
 * Single Number II  (Medium)
 * Pattern: Bits  >  XOR cancellation
 *
 * PROBLEM
 * Every value appears three times except one, which appears once. Return it. O(1) extra
 * memory.
 *
 * NOTE
 * Every element appears three times except one. Constant memory. The ones/twos bit
 * automaton, or a count per bit mod 3.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {2, 2, 3, 2}
 *     Output: 3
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
