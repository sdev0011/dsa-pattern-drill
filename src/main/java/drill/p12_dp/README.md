# 12. Dynamic programming

**When you see this:** An optimal answer reuses smaller answers, and the same subproblem would be solved many times by a naive recursion.

## The shared shape

```java
// Name the state as the arguments of the recursion you wish you could run.
// The transition is the last decision.
// The loop runs in dependency order.
// 0/1 knapsack: capacity loop goes downward.
// Unbounded: capacity loop goes upward.
```

## Which subpattern?

**Take or skip** (1D) for a sequence of items with a small leftover state: houses, coins, knapsack capacity. **Sequences / two strings** (a 2D table over prefixes) for LIS, LCS and edit distance. **Grid and interval** DP when a cell depends on its top or left neighbours, or an interval depends on shorter intervals.

| Subpattern | Reach for it when |
|---|---|
| [Take or skip](s1_linear/README.md) | A sequence of items, each taken at most once or as many times as you want, and the future only cares about a small leftover (capacity, previous house, remaining sum). |
| [Sequences and two strings](s2_seq/README.md) | Two strings, or one array where the answer is a subsequence. n around 1e3 fits an n^2 table. n at 1e5 on an increasing subsequence does not. |
| [Grid and interval DP](s3_grid/README.md) | A cell depends only on cells above or to the left, or an interval answer depends only on strictly shorter intervals. |

## Recognition check

> Houses in a line, you cannot rob two adjacent houses. Maximize the money. Then they put the houses in a circle.

<details><summary>Answer</summary>

Linear take-or-skip. The circle is two linear runs, one excluding each end, not a new state.

</details>

Work through the subpattern folders in order. Each one has its own README with the template, then four questions.
