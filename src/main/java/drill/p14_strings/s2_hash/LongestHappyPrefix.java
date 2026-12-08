package drill.p14_strings.s2_hash;

import java.util.*;
import drill.common.*;

/*
 * Longest Happy Prefix  (Hard)
 * Pattern: Trie and string match  >  Rolling hash and KMP
 *
 * PROBLEM
 * A happy prefix is a non-empty prefix of s that is also a suffix of s, without being the
 * whole string. Return the longest happy prefix, or "" if there is none.
 *
 * HINT
 * Longest proper prefix that is also a suffix. That is exactly pi[n - 1] from the KMP
 * table, not a hash. Return the slice, not the length.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  s = "level"
 *     Output: "l"
 *     Explanation: "l" is both a prefix and a suffix of "level". "le" is not a suffix.
 *
 *   Example 2
 *     Input:  s = "ababab"
 *     Output: "abab"
 *
 * CONSTRAINTS
 *   - 1 <= s.length <= 10^5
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
 * The pattern has wildcards. A plain hash equality fails. KMP also fails. Say so; the
 * fallback is a scan, or a hash per wildcard class if the wildcard set is tiny.
 *   Which line of your code breaks?
 */
public class LongestHappyPrefix {
    public String longestPrefix(String s) {
        throw new UnsupportedOperationException("TODO");
    }
}
