package drill.p02_sliding_window.s2_shrink;

import java.util.*;
import drill.common.*;

/*
 * Minimum Window Substring  (Hard)
 * Pattern: Sliding window  >  Shrink until valid
 *
 * PROBLEM
 * Given strings s and t, return the shortest substring of s that contains every character
 * of t, including duplicates. If t has two 'a's, the window needs at least two 'a's.
 *
 * If no such substring exists, return the empty string "". When an answer exists it is
 * unique.
 *
 * HINT
 * Shortest window of s covering all of t, with multiplicities. Update the answer inside the
 * shrink, then return the slice.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  s = "ADOBECODEBANC", t = "ABC"
 *     Output: "BANC"
 *     Explanation: "BANC" contains A, B and C, and no shorter window of s contains all
 *     three.
 *
 *   Example 2
 *     Input:  s = "a", t = "a"
 *     Output: "a"
 *
 * CONSTRAINTS
 *   - 1 <= s.length, t.length <= 10^5
 *   - ASCII letters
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
public class MinimumWindowSubstring {
    public String minWindow(String s, String t) {
        throw new UnsupportedOperationException("TODO");
    }
}
