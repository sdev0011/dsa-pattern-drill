package drill.p10_graphs.s2_topo;

import java.util.*;
import drill.common.*;

/*
 * Alien Dictionary  (Hard)
 * Pattern: Graphs  >  Topological order
 *
 * PROBLEM
 * An alien language uses lowercase English letters, but in an unknown order. You are given
 * words already sorted in that alien order.
 *
 * Return a string with every letter that appears in the words, arranged in an order
 * consistent with the sorting. If several orders are valid, return any one. If the input is
 * contradictory, return "". A word followed by its own proper prefix (for example "abc" and
 * then "ab") is contradictory.
 *
 * HINT
 * Sorted dictionary of words. Derive one letter order. Compare adjacent words for the first
 * difference and add that precedence edge. If a word is a proper prefix of the previous
 * word, the input is invalid.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  words = {"wrt", "wrf", "er", "ett", "rftt"}
 *     Output: "wertf"
 *     Explanation: wrt before wrf gives t < f. wrf before er gives w < e. er before
 *     ett gives r < t. ett before rftt gives e < r. Together: w, e, r, t, f.
 *
 *   Example 2
 *     Input:  words = {"z", "x"}
 *     Output: "zx"
 *
 * CONSTRAINTS
 *   - 1 <= words.length <= 100
 *   - 1 <= words[i].length <= 100
 *   - lowercase English letters
 *
 * Target: O(total letters) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * You may take at most W ready nodes per step. Same Kahn loop, but each round pops at most
 * W zeros. That round count is the number of terms.
 *   Which line of your code breaks?
 */
public class AlienDictionary {
    public String alienOrder(String[] words) {
        throw new UnsupportedOperationException("TODO");
    }
}
