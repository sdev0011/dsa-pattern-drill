package drill.p02_sliding_window.s1_fixed;

import java.util.*;
import drill.common.*;

/*
 * Find All Anagrams  (Medium)
 * Pattern: Sliding window  >  Fixed length
 *
 * PROBLEM
 * Given two lowercase strings s and p, find every index i in s where the substring of
 * length p.length() starting at i is an anagram of p (the same letters with the same
 * counts).
 *
 * Return the starting indexes in increasing order.
 *
 * HINT
 * Return every start index in s where the window of length p.length() is an anagram of p.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  s = "cbaebabacd", p = "abc"
 *     Output: [0, 6]
 *     Explanation: The substring at index 0 is "cba" and the one at index 6 is "bac".
 *     Both are anagrams of "abc".
 *
 *   Example 2
 *     Input:  s = "abab", p = "ab"
 *     Output: [0, 1, 2]
 *
 * CONSTRAINTS
 *   - 1 <= s.length, p.length <= 3 * 10^4
 *   - lowercase English letters
 *
 * Target: O(n) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * k is no longer fixed. Switch to the shrink template. Do not keep a deque unless the
 * question asks for the max inside every window.
 *   Which line of your code breaks?
 */
public class FindAllAnagrams {
    public List<Integer> findAnagrams(String s, String p) {
        throw new UnsupportedOperationException("TODO");
    }
}
