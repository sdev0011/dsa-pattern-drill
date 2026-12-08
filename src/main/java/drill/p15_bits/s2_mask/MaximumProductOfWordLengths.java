package drill.p15_bits.s2_mask;

import java.util.*;
import drill.common.*;

/*
 * Maximum Product of Word Lengths  (Medium)
 * Pattern: Bits  >  Bitmasks
 *
 * PROBLEM
 * Lowercase words. Return the max of length(a) * length(b) over pairs of words sharing no
 * letter, or 0.
 *
 * NOTE
 * Two words share no letter. Maximize the product of their lengths. A 26-bit signature per
 * word, then a double loop of AND == 0.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  words = {"abcw", "baz", "foo", "bar", "xtfn", "abcdef"}
 *     Output: 16
 *
 *   Example 2
 *     Input:  words = {"a", "ab", "abc", "d", "cd", "bcd", "abcd"}
 *     Output: 4
 *
 * CONSTRAINTS
 *   - 2 <= words.length <= 1000
 *   - 1 <= words[i].length <= 1000
 *   - lowercase English letters
 *
 * Target: O(n^2 + total chars) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * n is 40. A mask of visited items is impossible. Say the bound and look for a different
 * state (meet in the middle splits 40 into two 20s).
 *   Which line of your code breaks?
 */
public class MaximumProductOfWordLengths {
    public int maxProduct(String[] words) {
        throw new UnsupportedOperationException("TODO");
    }
}
