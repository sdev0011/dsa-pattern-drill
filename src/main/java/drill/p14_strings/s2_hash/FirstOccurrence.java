package drill.p14_strings.s2_hash;

import java.util.*;
import drill.common.*;

/*
 * Find the Index of the First Occurrence  (Easy)
 * Pattern: Trie and string match  >  Rolling hash and KMP
 *
 * PROBLEM
 * Given strings haystack and needle (needle is not empty), return the index of the first
 * place needle appears in haystack, or -1 if it does not appear.
 *
 * Do not call indexOf or contains: implement KMP or a rolling hash yourself.
 *
 * HINT
 * Needle in a haystack. Write KMP, or a rolling hash with a direct compare on a hit. The
 * O(nm) scan is the baseline you should be able to beat.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  haystack = "sadbutsad", needle = "sad"
 *     Output: 0
 *     Explanation: "sad" first appears at index 0 (and again at index 6).
 *
 *   Example 2
 *     Input:  haystack = "leetcode", needle = "leeto"
 *     Output: -1
 *
 * CONSTRAINTS
 *   - 1 <= haystack.length, needle.length <= 10^4
 *   - lowercase English letters
 *
 * Target: O(n + m) time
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
public class FirstOccurrence {
    public int strStr(String haystack, String needle) {
        throw new UnsupportedOperationException("TODO");
    }
}
