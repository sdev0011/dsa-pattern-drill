package drill.p11_backtracking.s3_prune;

import java.util.*;
import drill.common.*;

/*
 * Sudoku Solver  (Hard)
 * Pattern: Backtracking  >  Pruned search
 *
 * PROBLEM
 * Fill the '.' cells of a 9x9 board in place so every row, column and 3x3 box holds 1-9
 * once, without changing any given digit. The puzzle can be solved; any valid completion is
 * accepted.
 *
 * NOTE
 * Fill the board. The choice is a digit in the next empty cell that does not occur in that
 * row, column, or box. Write the digit, recurse, erase on failure. Return the first
 * completion.
 *
 * EXAMPLES
 *   Example 1
 *     Input (rows):  53..7.... / 6..195... / .98....6. / 8...6...3 / 4..8.3..1 / 7...2...6 / .6....28. / ...419..5 / ....8..79
 *     After (rows):  534678912 / 672195348 / 198342567 / 859761423 / 426853791 / 713924856 / 961537284 / 287419635 / 345286179
 *
 * CONSTRAINTS
 *   - board is 9 x 9
 *   - board[i][j] is '1'-'9' or '.'
 *   - the puzzle can be solved
 *
 * Target: Pruned 9^(empties)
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
public class SudokuSolver {
    public void solveSudoku(char[][] board) {
        throw new UnsupportedOperationException("TODO");
    }
}
