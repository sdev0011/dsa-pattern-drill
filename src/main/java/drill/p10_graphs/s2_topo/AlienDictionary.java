package drill.p10_graphs.s2_topo;

import java.util.*;
import drill.common.*;

/*
 * Alien Dictionary  (Hard)
 * Pattern: Graphs  >  Topological order
 *
 * Sorted dictionary of words. Derive one letter order. Compare adjacent words for the first
 * difference and add that precedence edge. If a word is a proper prefix of the previous
 * word, the input is invalid.
 *
 * CONTRACT
 * words are sorted in an unknown alphabet (lowercase letters). Return a string of every
 * letter that appears, in an order consistent with the dictionary (any valid order), or ""
 * if no order exists. A word followed by its own proper prefix ("abc" then "ab") is
 * invalid.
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
