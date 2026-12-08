package drill.p14_strings.s2_hash;

import java.util.*;
import drill.common.*;

/*
 * Repeated DNA Sequences  (Medium)
 * Pattern: Trie and string match  >  Rolling hash and KMP
 *
 * PROBLEM
 * A DNA string is made of the letters 'A', 'C', 'G' and 'T'. Return every substring of
 * length 10 that appears more than once in s. List each such substring once, in any order.
 *
 * HINT
 * A string of A/C/G/T. Return every substring of length 10 that occurs more than once. A
 * rolling hash or an encoded 20-bit key (2 bits per base) both work. A set of seen hashes
 * and a set of emitted answers.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  s = "AAAAACCCCCAAAAACCCCCCAAAAAGGGTTT"
 *     Output: ["AAAAACCCCC", "CCCCCAAAAA"]  (any order)
 *     Explanation: Both of these 10-letter strings appear twice.
 *
 *   Example 2
 *     Input:  s = "AAAAAAAAAAAAA"
 *     Output: ["AAAAAAAAAA"]  (any order)
 *
 * CONSTRAINTS
 *   - 1 <= s.length <= 10^5
 *   - s[i] is 'A', 'C', 'G' or 'T'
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
public class RepeatedDNASequences {
    public List<String> findRepeatedDnaSequences(String s) {
        throw new UnsupportedOperationException("TODO");
    }
}
