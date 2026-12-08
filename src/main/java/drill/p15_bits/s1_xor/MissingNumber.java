package drill.p15_bits.s1_xor;

import java.util.*;
import drill.common.*;

/*
 * Missing Number  (Easy)
 * Pattern: Bits  >  XOR cancellation
 *
 * PROBLEM
 * nums holds n distinct values from 0..n, one missing. Return the missing value. O(1) extra
 * memory.
 *
 * NOTE
 * Array contains n distinct numbers from 0..n except one. xor the indexes and the values,
 * or use the closed sum. Watch overflow on the sum formula; xor does not overflow.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {3, 0, 1}
 *     Output: 2
 *
 *   Example 2
 *     Input:  nums = {0, 1}
 *     Output: 2
 *
 * CONSTRAINTS
 *   - 1 <= n == nums.length <= 10^4
 *   - 0 <= nums[i] <= n, all distinct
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
public class MissingNumber {
    public int missingNumber(int[] nums) {
        throw new UnsupportedOperationException("TODO");
    }
}
