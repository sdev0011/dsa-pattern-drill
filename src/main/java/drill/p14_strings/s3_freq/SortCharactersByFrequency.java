package drill.p14_strings.s3_freq;

import java.util.*;
import drill.common.*;

/*
 * Sort Characters By Frequency  (Medium)
 * Pattern: Trie and string match  >  Whole-string frequency
 *
 * PROBLEM
 * Given a string s, rearrange it so that characters that appear more often come first. All
 * copies of a character must be next to each other. Ties may be in any order. Uppercase and
 * lowercase letters are different characters.
 *
 * HINT
 * Reorder the string so higher frequency comes first. Ties can go either way unless the
 * prompt says otherwise. A bucket of characters indexed by frequency is linear; a heap is
 * fine and slower.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  s = "tree"
 *     Output: "eert" or "eetr"
 *     Explanation: 'e' appears twice, so it comes first. 'r' and 't' appear once each
 *     and can go in either order.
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
