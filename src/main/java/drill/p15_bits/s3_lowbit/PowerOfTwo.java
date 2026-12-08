package drill.p15_bits.s3_lowbit;

import java.util.*;
import drill.common.*;

/*
 * Power of Two  (Easy)
 * Pattern: Bits  >  Lowest bit and ranges
 *
 * PROBLEM
 * Return true iff n == 2^k for some k >= 0.
 *
 * NOTE
 * True iff n is 2^k for k >= 0. Reject n <= 0. The single-bit test is the answer; a loop
 * that divides by 2 is the baseline.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  n = 1
 *     Output: true
 *
 *   Example 2
 *     Input:  n = 16
 *     Output: true
 *
 * CONSTRAINTS
 *   - -2^31 <= n <= 2^31 - 1
 *
 * Target: O(1) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * The range AND is not a bit count. While the range endpoints differ, the trailing bit that
 * differs will be 0 in the answer. Strip the low bit of the right endpoint until it is <=
 * the left, or shift both until they match.
 *   Which line of your code breaks?
 */
public class PowerOfTwo {
    public boolean isPowerOfTwo(int n) {
        throw new UnsupportedOperationException("TODO");
    }
}
