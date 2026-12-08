package drill.p11_backtracking.s2_perm;

import java.util.*;
import drill.common.*;

/*
 * Letter Tile Possibilities  (Medium)
 * Pattern: Backtracking  >  Permutations
 *
 * PROBLEM
 * You have a set of letter tiles (uppercase letters). Return how many different non-empty
 * sequences you can spell, using each tile at most once. Sequences of any length count.
 *
 * HINT
 * Count distinct sequences you can build from the tiles, of every length, not only full
 * permutations. Record at every depth, and still use the duplicate skip.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  tiles = "AAB"
 *     Output: 8
 *     Explanation: "A", "B", "AA", "AB", "BA", "AAB", "ABA", "BAA": 8 sequences.
 *
 *   Example 2
 *     Input:  tiles = "AAABBC"
 *     Output: 188
 *
 * CONSTRAINTS
 *   - 1 <= tiles.length <= 7
 *   - uppercase English letters
 *
 * Target: O(n!) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * You only need the next permutation in lexicographic order, not all of them. That is an
 * in-place pivot swap, not a search tree.
 *   Which line of your code breaks?
 */
public class LetterTilePossibilities {
    public int numTilePossibilities(String tiles) {
        throw new UnsupportedOperationException("TODO");
    }
}
