package drill.p15_bits.s3_lowbit;

import java.util.*;
import drill.common.*;

/*
 * Counting Bits  (Easy)
 * Pattern: Bits  >  Lowest bit and ranges
 *
 * PROBLEM
 * Return ans of length n + 1 where ans[i] is the number of set bits in i. One pass, no per-
 * number loop.
 *
 * NOTE
 * For every i from 0 to n, the number of set bits. dp[i] = dp[i & (i - 1)] + 1, or dp[i >>
 * 1] plus the low bit. One pass, no per-number loop required.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  n = 2
 *     Output: {0, 1, 1}
 *
 *   Example 2
 *     Input:  n = 5
 *     Output: {0, 1, 1, 2, 1, 2}
 *
 * CONSTRAINTS
 *   - 0 <= n <= 10^5
 *
 * Target: O(n) time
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
public class CountingBits {
    public int[] countBits(int n) {
        throw new UnsupportedOperationException("TODO");
    }
}
