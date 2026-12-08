# Dynamic programming > Grid and interval DP

> **Signal:** A cell depends only on cells above or to the left, or an interval answer depends only on strictly shorter intervals.  
> **Invariant (say this before you code):** When you fill dp[l][r], every dp of a shorter interval is already final. Loop by length, not by the left index alone.

## The idea

**Grid DP**: when you may only move right or down, each cell can be reached only from above or from the left, so `dp[i][j] = cell + best(dp[i-1][j], dp[i][j-1])`. Fill row by row.

**Interval DP**: `dp[l][r]` is the answer for the sub-array from l to r. It depends only on shorter intervals, so fill by **increasing length**. For Burst Balloons, choose the **last** balloon k to burst inside (l, r): it earns `a[l] * a[k] * a[r]`, plus the best of the two sides.

## When to use it

- Unique paths, minimum path sum, maximal square.
- Burst balloons, matrix-chain-like "split" problems.

## Step by step

1. Grid: handle the first row and first column (only one way in), then fill the rest.
2. Maximal square: if the cell is '1', `dp = 1 + min(top, left, top-left)`.
3. Interval: pad with 1s if needed; `for len`, `for l`, `r = l + len`; `for k in (l, r)`: `dp[l][r] = max(dp[l][r], dp[l][k] + dp[k][r] + cost)`.

## Loop condition and pointer moves

- Grid: row-major order guarantees top and left are ready.
- Interval: loop by length first. Looping only by l breaks the dependency order.

## Java template

```java
// Min path sum, moves only right or down.
int[][] dp = new int[n][m];
dp[0][0] = grid[0][0];
for (int i = 0; i < n; i++) {
    for (int j = 0; j < m; j++) {
        if (i == 0 && j == 0) continue;
        int best = Integer.MAX_VALUE;
        if (i > 0) best = Math.min(best, dp[i - 1][j]);
        if (j > 0) best = Math.min(best, dp[i][j - 1]);
        dp[i][j] = best + grid[i][j];
    }
}
// Maximal square of 1s: if cell is 1,
// dp[i][j] = 1 + min(dp[i-1][j], dp[i][j-1], dp[i-1][j-1]), with out-of-range as 0.

// Interval DP, split cost. Fill shorter lengths first.
// for len in 2..n:
//   for l in 0..n-len:
//     r = l + len - 1
//     for k in l..r-1: dp[l][r] = min(dp[l][r], dp[l][k] + dp[k+1][r] + cost(l, r))
// Burst balloons is different: pad nums with 1s, dp[l][r] is the open interval (l, r),
// and the last balloon k contributes nums[l] * nums[k] * nums[r].
```

## Worked trace

Input: `[[1,3,1],[1,5,1],[4,2,1]]`

| Move | State after the move |
|---|---|
| row 0 | 1, 4, 5 |
| row 1 | 2, 7, 6 |
| row 2 | 6, 8, 7 → answer 7 |

## Common mistakes

- Using grid DP when you can also move up or left; that becomes a shortest-path problem.
- In Burst Balloons, choosing the **first** balloon to burst instead of the last.
- Burst balloons without the padded 1s on both ends, so the coins formula a[l] * a[k] * a[r] reads outside the open interval. The interval is exclusive of the ends you have not burst.

## Complexity

Grid O(rows * cols). Interval O(n^3).

## Mutation to practise after the questions

The grid path may move in all four directions. Left/top DP is wrong. That is a shortest path on a graph.

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [Unique Paths](UniquePaths.java) | Easy | Grid, only right and down. Count paths to the bottom-right. Obstacles, if present, zero out that cell and do not arrive through it. | O(nm) time |
| 2 | [Minimum Path Sum](MinimumPathSum.java) | Medium | Non-negative grid, right and down, minimize the sum. In-place overwrite of the grid is allowed only if the caller does not need it. | O(nm) time |
| 3 | [Maximal Square](MaximalSquare.java) | Medium | Binary matrix. Largest square of 1s, return its area. The recurrence is the min of the three already-finished neighbors, plus one. | O(nm) time |
| 4 | [Burst Balloons](BurstBalloons.java) | Hard | Burst every balloon. Coins are left * balloon * right at the moment it bursts. Pad with 1s. dp on the open interval. This is not the split-cost template with a different function pasted in; the last burst is the split. | O(n^3) time |
