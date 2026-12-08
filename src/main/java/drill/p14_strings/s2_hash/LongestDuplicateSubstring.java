package drill.p14_strings.s2_hash;

import java.util.*;
import drill.common.*;

/*
 * Longest Duplicate Substring  (Hard)
 * Pattern: Trie and string match  >  Rolling hash and KMP
 *
 * PROBLEM
 * Lowercase s. Return a longest substring that occurs at least twice (occurrences may
 * overlap); if several have that length, any one. Return "" if none. n can be 30000: no
 * O(n^2) table.
 *
 * NOTE
 * Longest substring that appears at least twice. Binary search the length. For a fixed
 * length, rolling-hash every window and look for a repeated hash, then confirm the
 * characters. n can be 1e5, so the O(n^2) DP is out.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  s = "banana"
 *     Output: "ana"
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
