package drill.p11_backtracking.s3_prune;

import java.util.*;
import drill.common.*;

/*
 * Word Search  (Medium)
 * Pattern: Backtracking  >  Pruned search
 *
 * PROBLEM
 * Given a grid of letters and a word, return true if the word can be traced through
 * adjacent cells (up, down, left, right), with each cell used at most once in that word.
 *
 * When the method returns, the board must look exactly as it did before (the tests check).
 *
 * HINT
 * Board of letters, one word. Adjacent cells, no reuse. Mark and unmark. Existential:
 * return on the first success.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     board = [ABCE, SFCS, ADEE]
 *     word = "ABCCED" -> true
 *     word = "SEE"    -> true
 *     word = "ABCB"   -> false (would reuse a cell)
 *     Explanation: A-B-C runs along the top row, then C-E-D bends down and left.
 *     "ABCB" would have to reuse the B.
 *
 * CONSTRAINTS
 *   - 1 <= rows, cols <= 6
 *   - 1 <= word.length <= 15
 *   - board and word hold English letters
 *
 * Target: O(board * 4^word) worst
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * n exceeds about 12 for an n-queens-style search with no closed form. Say the bound.
 * Bitmasks on columns and diagonals are the same prune, faster.
 *   Which line of your code breaks?
 */
public class WordSearch {
    public boolean exist(char[][] board, String word) {
        throw new UnsupportedOperationException("TODO");
    }
}
