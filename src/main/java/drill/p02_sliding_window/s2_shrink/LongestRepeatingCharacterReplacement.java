package drill.p02_sliding_window.s2_shrink;

import java.util.*;
import drill.common.*;

/*
 * Longest Repeating Character Replacement  (Medium)
 * Pattern: Sliding window  >  Shrink until valid
 *
 * PROBLEM
 * s is uppercase A-Z. You may change at most k characters. Return the longest substring
 * that can be made of one repeated letter.
 *
 * NOTE
 * You may change at most k characters. Window is valid while (length - maxFreq) <= k.
 * maxFreq need not drop exactly; a stale max only makes the window conservative.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  s = "ABAB", k = 2
 *     Output: 4
 *
 *   Example 2
 *     Input:  s = "AABABBA", k = 1
 *     Output: 4
 *
 * CONSTRAINTS
 *   - 1 <= s.length <= 10^5
 *   - s is uppercase English letters
 *   - 0 <= k <= s.length
 *
 * Target: O(n) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * Values may be negative and you still want a shortest subarray with sum at least k. The
 * shrink proof dies. Use prefix plus a monotonic deque.
 *   Which line of your code breaks?
 */
public class LongestRepeatingCharacterReplacement {
    public int characterReplacement(String s, int k) {
        throw new UnsupportedOperationException("TODO");
    }
}
