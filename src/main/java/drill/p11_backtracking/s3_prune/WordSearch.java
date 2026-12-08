package drill.p11_backtracking.s3_prune;

import java.util.*;
import drill.common.*;

/*
 * Word Search  (Medium)
 * Pattern: Backtracking  >  Pruned search
 *
 * PROBLEM
 * Return true if word can be traced through adjacent cells (4 directions) without reusing a
 * cell. The board must look the same afterwards (the tests check).
 *
 * NOTE
 * Board of letters, one word. Adjacent cells, no reuse. Mark and unmark. Existential:
 * return on the first success.
 *
 * EXAMPLES
 *   Example 1
 *     board = [ABCE, SFCS, ADEE]
 *     word = "ABCCED" -> true
 *     word = "SEE"    -> true
 *     word = "ABCB"   -> false (would reuse a cell)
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
