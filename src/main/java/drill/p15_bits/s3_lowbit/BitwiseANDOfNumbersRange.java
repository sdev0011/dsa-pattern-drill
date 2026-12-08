package drill.p15_bits.s3_lowbit;

import java.util.*;
import drill.common.*;

/*
 * Bitwise AND of Numbers Range  (Medium)
 * Pattern: Bits  >  Lowest bit and ranges
 *
 * PROBLEM
 * Given 0 <= left <= right, return the bitwise AND of every integer from left to right
 * inclusive. Do not loop over the range.
 *
 * HINT
 * AND of every integer in [left, right]. The bits that differ inside the range die. Shift
 * until left == right, then shift back.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  left = 5, right = 7
 *     Output: 4
 *     Explanation: 5 & 6 & 7 = 101 & 110 & 111 = 100 = 4.
 *
 *   Example 2
 *     Input:  left = 0, right = 0
 *     Output: 0
 *
 * CONSTRAINTS
 *   - 0 <= left <= right <= 2^31 - 1
 *
 * Target: O(1) or O(32) time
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
public class BitwiseANDOfNumbersRange {
    public int rangeBitwiseAnd(int left, int right) {
        throw new UnsupportedOperationException("TODO");
    }
}
