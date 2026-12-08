package drill.p14_strings.s2_hash;

import java.util.*;
import drill.common.*;

/*
 * Find the Index of the First Occurrence  (Easy)
 * Pattern: Trie and string match  >  Rolling hash and KMP
 *
 * Needle in a haystack. Write KMP, or a rolling hash with a direct compare on a hit. The
 * O(nm) scan is the baseline you should be able to beat.
 *
 * CONTRACT
 * Return the index of the first occurrence of needle (non-empty) in haystack, or -1. Do not
 * call indexOf/contains: write KMP or a rolling hash.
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
