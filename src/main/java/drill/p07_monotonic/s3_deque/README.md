# Monotonic stack and deque > Monotonic deque

> **Signal:** The max or min of every window of length k, in linear time. Or the shortest subarray with sum at least k when values may be negative.  
> **Invariant (say this before you code):** The deque holds indexes in the window, and their values are sorted. The front is the answer. An index leaves the front when it falls out of the window, and leaves the back when the new value dominates it.

## The idea

For the maximum of every window of size k, keep a deque of indexes whose values are **decreasing** from front to back. The front is always the maximum of the current window. When a new value arrives, pop smaller values from the **back** (they can never be the maximum again while the new value is in the window). Pop the **front** when its index slides out of the window.

## When to use it

- "Max (or min) of every window of size k."
- DP where dp[i] needs the best dp value among the last k indexes (Jump Game VI).
- Shortest subarray with sum at least k when values can be negative (prefix sums plus an increasing deque).

## Step by step

1. For each i: if the front index is `<= i - k`, poll it from the front (it expired).
2. While the back's value `<= a[i]`, poll from the back.
3. Offer i at the back.
4. If `i >= k - 1`, the answer for this window is `a[deque.peekFirst()]`.

## Loop condition and pointer moves

- Order matters: expire the front, clean the back, add i, then read the front.
- Use `<=` when cleaning the back so equal values don't pile up (either choice is correct for a max).

## Java template

```java
// Max of every window of length k. Deque values are decreasing.
Deque<Integer> dq = new ArrayDeque<>();
int[] ans = new int[n - k + 1];
for (int i = 0; i < n; i++) {
    while (!dq.isEmpty() && dq.peekFirst() <= i - k) dq.pollFirst();
    while (!dq.isEmpty() && a[dq.peekLast()] <= a[i]) dq.pollLast();
    dq.offerLast(i);
    if (i >= k - 1) ans[i - k + 1] = a[dq.peekFirst()];
}

// Shortest subarray with sum >= k, values may be negative.
// Increasing deque of prefix indexes.
long[] p = new long[n + 1];
for (int i = 0; i < n; i++) p[i + 1] = p[i] + a[i];
dq.clear();
int best = n + 1;
for (int i = 0; i <= n; i++) {
    while (!dq.isEmpty() && p[i] - p[dq.peekFirst()] >= k) {
        best = Math.min(best, i - dq.pollFirst());
    }
    while (!dq.isEmpty() && p[dq.peekLast()] >= p[i]) dq.pollLast();
    dq.offerLast(i);
}
```

## Worked trace

Input: `a = [1, 3, −1, −3, 5], k = 3`

| Move | State after the move |
|---|---|
| i=1 | 3 dominates 1 → dq [1] |
| i=2 | dq [1,2] · window full → ans 3 |
| i=3 | dq [1,2,3] · ans 3 |
| i=4 | front 1 expired · 5 dominates → dq [4] · ans 5 → [3,3,5] |

## Common mistakes

- Reading the front before expiring old indexes.
- Using a heap: correct, but O(n log k), and you will be asked for O(n).
- With only positive values and a sum target, a plain sliding window is simpler; say so.
- Popping the front after you insert, so you evict the current index. Drop expired indexes first, then dominate the back, then read the front.

## Complexity

O(n) time, O(k) memory.

## Choose this, not Next greater or smaller, when...

- Choose the deque when the window has a fixed length k and indexes expire from the front.
- Choose the plain stack when nothing expires and you want the nearest greater/smaller on one side.

## Mutation to practise after the questions

Window sum at least k with positive values only. A deque is unnecessary; the shrink window is simpler and you should say that.

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [Sliding Window Maximum](SlidingWindowMaximum.java) | Hard | Max of every window of size k. A heap is O(n log k) and acceptable only as a baseline you then replace. | O(n) time |
| 2 | [Shortest Subarray with Sum at Least K](ShortestSubarraySumAtLeastK.java) | Hard | Values may be negative, so a shrink window is incorrect. Prefix plus an increasing deque. | O(n) time |
| 3 | [Jump Game VI](JumpGameVI.java) | Medium | From i you may jump to i + 1 .. i + k. Maximize score. The best place you can arrive from is the max dp in the last k indexes: a deque of candidates. | O(n) time |
| 4 | [Constrained Subsequence Sum](ConstrainedSubsequenceSum.java) | Hard | Like Jump Game VI with a stated k. If your solution sorts each window, stop and use the deque. | O(n) time |
