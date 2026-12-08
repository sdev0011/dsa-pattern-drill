package drill.p02_sliding_window.s1_fixed;

import java.util.*;
import drill.common.*;

/*
 * Find All Anagrams  (Medium)
 * Pattern: Sliding window  >  Fixed length
 *
 * PROBLEM
 * Lowercase strings. Return every start index i (ascending) where s[i, i + p.length()) is
 * an anagram of p.
 *
 * NOTE
 * Return every start index in s where the window of length p.length() is an anagram of p.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  s = "cbaebabacd", p = "abc"
 *     Output: [0, 6]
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
