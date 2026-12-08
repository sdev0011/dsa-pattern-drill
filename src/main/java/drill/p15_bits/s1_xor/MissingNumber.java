package drill.p15_bits.s1_xor;

import java.util.*;
import drill.common.*;

/*
 * Missing Number  (Easy)
 * Pattern: Bits  >  XOR cancellation
 *
 * PROBLEM
 * nums holds n distinct numbers taken from the range 0 to n, so exactly one number in that
 * range is missing. Return it, using O(1) extra memory.
 *
 * HINT
 * Array contains n distinct numbers from 0..n except one. xor the indexes and the values,
 * or use the closed sum. Watch overflow on the sum formula; xor does not overflow.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {3, 0, 1}
 *     Output: 2
 *     Explanation: The range is 0 to 3, and 2 is missing.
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
