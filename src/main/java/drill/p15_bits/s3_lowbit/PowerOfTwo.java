package drill.p15_bits.s3_lowbit;

import java.util.*;
import drill.common.*;

/*
 * Power of Two  (Easy)
 * Pattern: Bits  >  Lowest bit and ranges
 *
 * True iff n is 2^k for k >= 0. Reject n <= 0. The single-bit test is the answer; a loop
 * that divides by 2 is the baseline.
 *
 * CONTRACT
 * Return true iff n == 2^k for some k >= 0.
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
