package drill.p14_strings.s2_hash;

import java.util.*;
import drill.common.*;

/*
 * Longest Duplicate Substring  (Hard)
 * Pattern: Trie and string match  >  Rolling hash and KMP
 *
 * PROBLEM
 * Given a lowercase string s, return any longest substring that appears at least twice in s
 * (the two copies may overlap). If several have the same length, any one is accepted. If no
 * substring repeats, return "".
 *
 * s can have 30,000 characters, so an O(n^2) table will not fit.
 *
 * HINT
 * Longest substring that appears at least twice. Binary search the length. For a fixed
 * length, rolling-hash every window and look for a repeated hash, then confirm the
 * characters. n can be 1e5, so the O(n^2) DP is out.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  s = "banana"
 *     Output: "ana"
 *     Explanation: "ana" appears starting at index 1 and at index 3. The copies
 *     overlap, which is allowed.
 *
 *   Example 2
 *     Input:  s = "abcd"
 *     Output: ""
 *
 * CONSTRAINTS
 *   - 2 <= s.length <= 3 * 10^4
 *   - lowercase English letters
 *
 * Target: O(n log n) hashes
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * The pattern has wildcards. A plain hash equality fails. KMP also fails. Say so; the
 * fallback is a scan, or a hash per wildcard class if the wildcard set is tiny.
 *   Which line of your code breaks?
 */
public class LongestDuplicateSubstring {
    public String longestDupSubstring(String s) {
        throw new UnsupportedOperationException("TODO");
    }
}
