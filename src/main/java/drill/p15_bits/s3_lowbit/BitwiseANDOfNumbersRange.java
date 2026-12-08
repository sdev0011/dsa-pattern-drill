package drill.p15_bits.s3_lowbit;

import java.util.*;
import drill.common.*;

/*
 * Bitwise AND of Numbers Range  (Medium)
 * Pattern: Bits  >  Lowest bit and ranges
 *
 * AND of every integer in [left, right]. The bits that differ inside the range die. Shift
 * until left == right, then shift back.
 *
 * CONTRACT
 * 0 <= left <= right <= Integer.MAX_VALUE. Return the AND of every integer in [left,
 * right]. Do not loop over the range.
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
