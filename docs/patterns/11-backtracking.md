# 11. Backtracking

**Signal.** Generate every valid structure, or search a choice tree you can abandon early.

```java
void dfs(State s) {
    if (done(s)) { out.add(copy(s)); return; }
    for (Choice c : choices(s)) {
        if (!ok(c, s)) continue;
        apply(c, s);
        dfs(s);
        undo(c, s);
    }
}
```

## 11.1 Subsets and combinations

- **Signal:** Each element is taken or not, order does not matter, so the recursion starts at index i and only moves forward.
- **Invariant:** The path holds the current subset. Recording a copy happens at every node for subsets, or only when the path length is k for combinations.
- **Pitfall:** Recording the live path list without copying it. The undo then corrupts every stored answer. Sort and skip a duplicate at j > i && a[j] == a[j - 1] before you take it.
- **Mutation:** Order matters. Forward-only indexes will miss permutations. Switch to the used-array template.

```java
void subsets(int i, int[] a, List<Integer> path, List<List<Integer>> out) {
    out.add(new ArrayList<>(path));
    for (int j = i; j < a.length; j++) {
        if (j > i && a[j] == a[j - 1]) continue; // a must be sorted
        path.add(a[j]);
        subsets(j + 1, a, path, out);
        path.remove(path.size() - 1);
    }
}
// Combination sum, reuse allowed: recurse at j, not j + 1.
// Combinations of k out of 1..n: stop when path.size() == k, and do not record on the way down.
```

Trace: `sorted a = [1, 2, 2]`

| move | state |
|---|---|
| record | [] · [1] · [1,2] · [1,2,2] |
| under [1] | j=2 is a second 2 at the same level → skip |
| record | [2] · [2,2] · then skip the second 2 → 6 subsets |

Drills:

- [Subsets](../../src/main/java/drill/p11_backtracking/s1_subsets/Subsets.java) (Medium): O(n * 2^n) time
- [Subsets II](../../src/main/java/drill/p11_backtracking/s1_subsets/SubsetsII.java) (Medium): O(n * 2^n) time
- [Combinations](../../src/main/java/drill/p11_backtracking/s1_subsets/Combinations.java) (Medium): O(k * C(n, k)) time
- [Combination Sum](../../src/main/java/drill/p11_backtracking/s1_subsets/CombinationSum.java) (Medium): O(2^(t/min)) typical

## 11.2 Permutations

- **Signal:** Every element is used once, and order matters. The recursion depth is n, not a moving start index.
- **Invariant:** used[i] is true while a[i] is in the path. A duplicate value is skipped when it equals the previous value and that previous value is not currently used (so the duplicates are taken in index order).
- **Pitfall:** The duplicate skip `used[i - 1]` must be false, not true. The wrong polarity either emits duplicates or emits nothing.
- **Mutation:** You only need the next permutation in lexicographic order, not all of them. That is an in-place pivot swap, not a search tree.

```java
void perm(int[] a, boolean[] used, List<Integer> path, List<List<Integer>> out) {
    if (path.size() == a.length) {
        out.add(new ArrayList<>(path));
        return;
    }
    for (int i = 0; i < a.length; i++) {
        if (used[i]) continue;
        if (i > 0 && a[i] == a[i - 1] && !used[i - 1]) continue;
        used[i] = true;
        path.add(a[i]);
        perm(a, used, path, out);
        path.remove(path.size() - 1);
        used[i] = false;
    }
}
// a must be sorted before the duplicate rule is valid.
```

Trace: `sorted a = [1, 1, 2]`

| move | state |
|---|---|
| depth 0, i=0 | take first 1 → [1,1,2], [1,2,1] |
| depth 0, i=1 | a[1]==a[0] and used[0] false → skip |
| depth 0, i=2 | take 2 → [2,1,1] · 3 = 3!/2! |

Drills:

- [Permutations](../../src/main/java/drill/p11_backtracking/s2_perm/Permutations.java) (Medium): O(n * n!) time
- [Permutations II](../../src/main/java/drill/p11_backtracking/s2_perm/PermutationsII.java) (Medium): O(n * n!) time
- [Letter Tile Possibilities](../../src/main/java/drill/p11_backtracking/s2_perm/LetterTilePossibilities.java) (Medium): O(n!) time
- [All Paths From Source to Target](../../src/main/java/drill/p11_backtracking/s2_perm/AllPathsFromSourceToTarget.java) (Medium): O(paths * length) time

## 11.3 Pruned search

- **Signal:** The search is exponential unless a partial placement can be rejected. Queens, sudoku, word search, parentheses.
- **Invariant:** Every mark made in apply is undone in reverse on the way out, including marks that were not the last thing you think about (diagonals, board letters).
- **Pitfall:** Returning true from a leaf without a caller that also returns true, so the success never reaches the top. Or unmarking a board cell after you have already returned the successful path and the caller still needs the board.
- **Mutation:** n exceeds about 12 for an n-queens-style search with no closed form. Say the bound. Bitmasks on columns and diagonals are the same prune, faster.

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

Trace: `n = 4 queens`

| move | state |
|---|---|
| row0 c0 | row1 c2 → row2 has no safe column → undo |
| row1 c3 | row2 c1 → row3 no safe column → undo to row0 |
| row0 c1 | row1 c3 · row2 c0 · row3 c2 → solved |

Drills:

- [Generate Parentheses](../../src/main/java/drill/p11_backtracking/s3_prune/GenerateParentheses.java) (Medium): Catalan number of leaves
- [Word Search](../../src/main/java/drill/p11_backtracking/s3_prune/WordSearch.java) (Medium): O(board * 4^word) worst
- [N-Queens](../../src/main/java/drill/p11_backtracking/s3_prune/NQueens.java) (Hard): Exponential, fine for n <= 9
- [Sudoku Solver](../../src/main/java/drill/p11_backtracking/s3_prune/SudokuSolver.java) (Hard): Pruned 9^(empties)
