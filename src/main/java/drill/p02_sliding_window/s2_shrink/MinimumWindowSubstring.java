package drill.p02_sliding_window.s2_shrink;

import java.util.*;
import drill.common.*;

/*
 * Minimum Window Substring  (Hard)
 * Pattern: Sliding window  >  Shrink until valid
 *
 * PROBLEM
 * Return the shortest substring of s containing every character of t with multiplicity, or
 * "" if none. The answer is unique when it exists. Characters are ASCII letters.
 *
 * NOTE
 * Shortest window of s covering all of t, with multiplicities. Update the answer inside the
 * shrink, then return the slice.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  s = "ADOBECODEBANC", t = "ABC"
 *     Output: "BANC"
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
