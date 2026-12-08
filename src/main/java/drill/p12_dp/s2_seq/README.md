# Dynamic programming > Sequences and two strings

> **Signal:** Two strings, or one array where the answer is a subsequence. n around 1e3 fits an n^2 table. n at 1e5 on an increasing subsequence does not.  
> **Invariant (say this before you code):** dp[i][j] is the answer for the prefixes s[0, i) and t[0, j). The loops start at 1 and read the characters at i - 1 and j - 1.

## The idea

For two strings, let `dp[i][j]` be the answer for the first i characters of a and the first j characters of b. Each cell looks at the last characters: if they match, extend the diagonal `dp[i-1][j-1]`; otherwise take the best of dropping one character (`dp[i-1][j]` or `dp[i][j-1]`). Row 0 and column 0 are the empty-prefix base cases.

LIS has a faster form: keep `tail[len]` = the smallest possible last value of an increasing subsequence of length len + 1, and binary search where each new number goes.

## When to use it

- LCS, edit distance, longest palindromic subsequence (the LCS of s and reverse(s)).
- LIS with n up to 10^5 (the O(n log n) tails method).

## Step by step

1. `dp = new int[n + 1][m + 1]`; fill row 0 and column 0 with the base case.
2. For i in 1..n, j in 1..m: compare `a.charAt(i - 1)` with `b.charAt(j - 1)`.
3. Match: `dp[i][j] = dp[i-1][j-1] + 1` (LCS) or `dp[i-1][j-1]` (edit distance).
4. No match: the best of the neighbour cells (plus 1 operation, for edit distance).
5. Answer: `dp[n][m]`.

## Loop condition and pointer moves

- Indexes in dp are lengths, so the characters are at `i - 1` and `j - 1`.
- LIS tails: for each x, find the first `tail[k] >= x` (strictly increasing), replace it, or append if none.

## Java template

```java
// LCS length.
int[][] dp = new int[n + 1][m + 1];
for (int i = 1; i <= n; i++) {
    for (int j = 1; j <= m; j++) {
        if (s.charAt(i - 1) == t.charAt(j - 1)) dp[i][j] = dp[i - 1][j - 1] + 1;
        else dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
    }
}
// Edit distance: base dp[i][0] = i, dp[0][j] = j.
// If chars match, dp[i][j] = dp[i - 1][j - 1].
// Else 1 + min(replace diagonal, delete dp[i - 1][j], insert dp[i][j - 1]).
// LPS: LCS of s and its reverse.

// LIS length, n large, strict increase.
int[] tail = new int[n];
int len = 0;
for (int x : a) {
    int i = lowerBound(tail, 0, len, x); // first tail[i] >= x
    if (i == len) len++;
    tail[i] = x;
}
// Non-decreasing LIS: first tail[i] > x, not >=.
```

## Worked trace

Input: `LIS of [3, 1, 4, 1, 5]`

| Move | State after the move |
|---|---|
| 3 | tails [3] · len 1 |
| 1 | replaces 3 → [1] |
| 4 | append → [1,4] · len 2 |
| 1, 5 | 1 replaces 1 · 5 appends → [1,4,5] · len 3 |

## Common mistakes

- Off-by-one between dp indexes and string indexes.
- Treating the tails array as the actual subsequence (it is not).
- O(n^2) LIS when n = 10^5.
- Using an O(n^2) LIS when n is 1e5. Patience sorting (tails array plus a lower bound) is the linearithmic form. The tails array is not the subsequence itself.

## Complexity

O(n * m) time and memory (rows can be rolled to O(m)). LIS O(n log n).

## Mutation to practise after the questions

You must return the subsequence, not its length. Parent pointers or a predecessor index, then walk backward. The tails array still does not store the answer.

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [Longest Increasing Subsequence](LongestIncreasingSubsequence.java) | Medium | Strict LIS length. If you only write the O(n^2) DP, also write the tails plus lower-bound form and say which constraint forces it. | O(n log n) time |
| 2 | [Longest Common Subsequence](LongestCommonSubsequence.java) | Medium | Length of the LCS of two strings. If a follow-up asks for the string, store parents and walk from (n, m) back to (0, 0). | O(nm) time |
| 3 | [Edit Distance](EditDistance.java) | Hard | Minimum inserts, deletes, and replacements. Base row and column are the distances to the empty string. A match costs 0, not 1. | O(nm) time |
| 4 | [Longest Palindromic Subsequence](LongestPalindromicSubsequence.java) | Medium | Not substring. LPS length is the LCS of the string and its reverse. A direct interval DP on dp[l][r] is the same cost and is the form to reuse for burst-style problems. | O(n^2) time |
