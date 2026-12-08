package drill.p11_backtracking.s3_prune;

import java.util.*;
import drill.common.*;

/*
 * Sudoku Solver  (Hard)
 * Pattern: Backtracking  >  Pruned search
 *
 * Fill the board. The choice is a digit in the next empty cell that does not occur in that
 * row, column, or box. Write the digit, recurse, erase on failure. Return the first
 * completion.
 *
 * CONTRACT
 * Fill the '.' cells of a 9x9 board in place so every row, column and 3x3 box holds 1-9
 * once. The input has exactly one solution.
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
