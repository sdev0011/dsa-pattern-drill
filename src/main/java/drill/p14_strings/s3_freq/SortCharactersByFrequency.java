package drill.p14_strings.s3_freq;

import java.util.*;
import drill.common.*;

/*
 * Sort Characters By Frequency  (Medium)
 * Pattern: Trie and string match  >  Whole-string frequency
 *
 * PROBLEM
 * Reorder s so characters appear in non-increasing order of frequency, each character's
 * copies together. Ties in any order. Upper and lower case are different characters.
 *
 * NOTE
 * Reorder the string so higher frequency comes first. Ties can go either way unless the
 * prompt says otherwise. A bucket of characters indexed by frequency is linear; a heap is
 * fine and slower.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  s = "tree"
 *     Output: "eert" or "eetr"
 *
 *   Example 2
 *     Input:  s = "cccaaa"
 *     Output: "cccaaa" or "aaaccc"
 *
 * CONSTRAINTS
 *   - 1 <= s.length <= 5 * 10^5
 *   - English letters and digits
 *
 * Target: O(n) time with buckets
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * The alphabet is Unicode. A length-26 array is wrong. Use a map, and say the cost.
 *   Which line of your code breaks?
 */
public class SortCharactersByFrequency {
    public String frequencySort(String s) {
        throw new UnsupportedOperationException("TODO");
    }
}
