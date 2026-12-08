package drill.p02_sliding_window.s2_shrink;

import java.util.*;
import drill.common.*;

/*
 * Longest Substring Without Repeating  (Medium)
 * Pattern: Sliding window  >  Shrink until valid
 *
 * PROBLEM
 * Return the length of the longest substring of s with no repeated character. s may contain
 * any char.
 *
 * NOTE
 * At most one of each character. Shrink while the newest char is duplicated.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  s = "abcabcbb"
 *     Output: 3
 *
 *   Example 2
 *     Input:  s = "bbbbb"
 *     Output: 1
 *
 * CONSTRAINTS
 *   - 0 <= s.length <= 5 * 10^4
 *   - s holds letters, digits, symbols and spaces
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
public class LongestSubstringWithoutRepeating {
    public int lengthOfLongestSubstring(String s) {
        throw new UnsupportedOperationException("TODO");
    }
}
