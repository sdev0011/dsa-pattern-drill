package drill.p14_strings.s3_freq;

import java.util.*;
import drill.common.*;

/*
 * Group Anagrams  (Medium)
 * Pattern: Trie and string match  >  Whole-string frequency
 *
 * PROBLEM
 * Lowercase strings. Group the strings that are anagrams of each other. Groups and members
 * in any order.
 *
 * NOTE
 * Cluster strings that are anagrams of each other. The map key is the signature. Do not
 * sort the groups more than the signature requires.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  strs = {"eat", "tea", "tan", "ate", "nat", "bat"}
 *     Output: [[bat], [nat, tan], [ate, eat, tea]]  (any order)
 *
 *   Example 2
 *     Input:  strs = {""}
 *     Output: [[""]]
 *
 * CONSTRAINTS
 *   - 1 <= strs.length <= 10^4
 *   - 0 <= strs[i].length <= 100
 *   - lowercase English letters
 *
 * Target: O(total chars) with counts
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
public class GroupAnagrams {
    public List<List<String>> groupAnagrams(String[] strs) {
        throw new UnsupportedOperationException("TODO");
    }
}
