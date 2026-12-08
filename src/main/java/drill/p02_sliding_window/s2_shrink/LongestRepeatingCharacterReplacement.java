package drill.p02_sliding_window.s2_shrink;

import java.util.*;
import drill.common.*;

/*
 * Longest Repeating Character Replacement  (Medium)
 * Pattern: Sliding window  >  Shrink until valid
 *
 * PROBLEM
 * You are given a string s of uppercase letters and an integer k. You may pick any
 * character of s and change it to any other uppercase letter, at most k times in total.
 *
 * Return the length of the longest substring that can consist of a single repeated letter
 * after those changes.
 *
 * HINT
 * You may change at most k characters. Window is valid while (length - maxFreq) <= k.
 * maxFreq need not drop exactly; a stale max only makes the window conservative.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  s = "ABAB", k = 2
 *     Output: 4
 *     Explanation: Change both 'A's to 'B' (or both 'B's to 'A'), and the whole string
 *     of length 4 becomes one repeated letter.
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
