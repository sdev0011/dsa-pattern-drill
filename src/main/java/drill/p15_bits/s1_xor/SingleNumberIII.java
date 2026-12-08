package drill.p15_bits.s1_xor;

import java.util.*;
import drill.common.*;

/*
 * Single Number III  (Medium)
 * Pattern: Bits  >  XOR cancellation
 *
 * PROBLEM
 * Exactly two values appear once; every other value appears twice. Return the two, in any
 * order. O(1) extra memory.
 *
 * NOTE
 * Two elements appear once, every other element twice. Return the two uniques. Split by a
 * bit that is set in the xor of everything.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {1, 2, 1, 3, 2, 5}
 *     Output: {3, 5}  (any order)
 *
 *   Example 2
 *     Input:  nums = {-1, 0}
 *     Output: {-1, 0}  (any order)
 *
 * CONSTRAINTS
 *   - 2 <= nums.length <= 3 * 10^4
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
public class SingleNumberIII {
    public int[] singleNumber(int[] nums) {
        throw new UnsupportedOperationException("TODO");
    }
}
