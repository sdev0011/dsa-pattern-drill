package drill.p11_backtracking.s3_prune;

import java.util.*;
import drill.common.*;

/*
 * N-Queens  (Hard)
 * Pattern: Backtracking  >  Pruned search
 *
 * PROBLEM
 * Place n queens on an n x n chessboard so that no two queens attack each other (no shared
 * row, column or diagonal). Return every such board, in any order.
 *
 * Each board is a list of n strings, where 'Q' is a queen and '.' is an empty square.
 *
 * HINT
 * Place n queens so no two share a column or diagonal. Return every board, or a count.
 * Columns plus two diagonal ids are the prune; checking the whole board each time is the
 * slow version.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  n = 4
 *     Output: [[.Q.., ...Q, Q..., ..Q.], [..Q., Q..., ...Q, .Q..]]
 *     Explanation: A 4 x 4 board has exactly two solutions, and they are mirror images
 *     of each other.
 *
 *   Example 2
 *     Input:  n = 1
 *     Output: [[Q]]
 *
 * CONSTRAINTS
 *   - 1 <= n <= 9
 *
 * Target: Exponential, fine for n <= 9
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
public class NQueens {
    public List<List<String>> solveNQueens(int n) {
        throw new UnsupportedOperationException("TODO");
    }
}
