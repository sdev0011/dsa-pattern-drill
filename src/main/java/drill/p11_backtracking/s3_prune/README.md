# Backtracking > Pruned search

> **Signal:** The search is exponential unless a partial placement can be rejected. Queens, sudoku, word search, parentheses.  
> **Invariant (say this before you code):** Every mark made in apply is undone in reverse on the way out, including marks that were not the last thing you think about (diagonals, board letters).

## The idea

Same choose, recurse, undo loop, but **reject a partial answer as soon as it breaks a rule**, instead of building complete answers and filtering them later. N-Queens keeps three boolean arrays (columns, and the two diagonal directions) so each check is O(1). Word search marks a cell as used while the path goes through it, and unmarks it when backing out.

## When to use it

- N-Queens, Sudoku, word search, generate parentheses.
- The full search is exponential, but most branches die early.

## Step by step

1. Choose the next slot (the next row, the next empty cell, the next letter).
2. For each option: if it breaks a rule, `continue`.
3. Mark it (set the board cell or the flags), recurse, and if the recursion found the answer and only one is needed, return true.
4. Unmark everything you marked, in reverse order.

## Loop condition and pointer moves

- Parentheses: you may add '(' while `open < n`, and ')' while `close < open`.
- Queens: the diagonal ids are `row - col + n - 1` and `row + col`.

## Java template

```java
boolean nQueens(int row, int n, boolean[] col, boolean[] d1, boolean[] d2) {
    if (row == n) return true;
    for (int c = 0; c < n; c++) {
        int id1 = row - c + n - 1;
        int id2 = row + c;
        if (col[c] || d1[id1] || d2[id2]) continue;
        col[c] = d1[id1] = d2[id2] = true;
        if (nQueens(row + 1, n, col, d1, d2)) return true;
        col[c] = d1[id1] = d2[id2] = false;
    }
    return false;
}
// Parentheses: open < n to place '(', close < open to place ')'.
// Word search: mark the cell as visited for the deeper call, unmark after.
// Do not allocate a new board; a single boolean grid or a sentinel char is enough.
```

## Worked trace

Input: `n = 4 queens`

| Move | State after the move |
|---|---|
| row0 c0 | row1 c2 → row2 has no safe column → undo |
| row1 c3 | row2 c1 → row3 no safe column → undo to row0 |
| row0 c1 | row1 c3 · row2 c0 · row3 c2 → solved |

## Common mistakes

- Forgetting to undo one of the marks (for example a diagonal), which silently breaks later branches.
- For an existence question, not returning the `true` up through every level.
- Allocating a new board at each step instead of marking and unmarking one board.
- Returning true from a leaf without a caller that also returns true, so the success never reaches the top. Or unmarking a board cell after you have already returned the successful path and the caller still needs the board.

## Complexity

Exponential in the worst case. The pruning is what makes it fast in practice.

## Mutation to practise after the questions

n exceeds about 12 for an n-queens-style search with no closed form. Say the bound. Bitmasks on columns and diagonals are the same prune, faster.

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [Generate Parentheses](GenerateParentheses.java) | Medium | n pairs. A partial string is legal while closes never exceed opens and opens never exceed n. Record only at length 2n. | Catalan number of leaves |
| 2 | [Word Search](WordSearch.java) | Medium | Board of letters, one word. Adjacent cells, no reuse. Mark and unmark. Existential: return on the first success. | O(board * 4^word) worst |
| 3 | [N-Queens](NQueens.java) | Hard | Place n queens so no two share a column or diagonal. Return every board, or a count. Columns plus two diagonal ids are the prune; checking the whole board each time is the slow version. | Exponential, fine for n <= 9 |
| 4 | [Sudoku Solver](SudokuSolver.java) | Hard | Fill the board. The choice is a digit in the next empty cell that does not occur in that row, column, or box. Write the digit, recurse, erase on failure. Return the first completion. | Pruned 9^(empties) |
