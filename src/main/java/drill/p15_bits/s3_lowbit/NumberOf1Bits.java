package drill.p15_bits.s3_lowbit;

import java.util.*;
import drill.common.*;

/*
 * Number of 1 Bits  (Easy)
 * Pattern: Bits  >  Lowest bit and ranges
 *
 * PROBLEM
 * Treat the 32-bit integer n as unsigned and return how many of its bits are 1 (its Hamming
 * weight). Negative inputs mean the top bit is set.
 *
 * HINT
 * Count the set bits of an unsigned 32-bit value. The Kernighan loop. In Java, use >>> or
 * treat the input as unsigned so a leading 1 does not sign-extend a loop.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  n = 11
 *     Output: 3
 *     Explanation: 11 in binary is 1011, which has three 1 bits.
 *
 *   Example 2
 *     Input:  n = 128
 *     Output: 1
 *
 * CONSTRAINTS
 *   - n is any 32-bit value, read as unsigned
 *
 * Target: O(number of set bits)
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
public class NumberOf1Bits {
    public int hammingWeight(int n) {
        throw new UnsupportedOperationException("TODO");
    }
}
