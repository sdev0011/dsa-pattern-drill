# Monotonic stack and deque > Next greater or smaller

> **Signal:** For each index, the nearest position on one side that is strictly greater or smaller.  
> **Invariant (say this before you code):** FIXED: For next greater, values on the stack are non-increasing from bottom to top (a decreasing stack). Everything still on the stack has no next greater yet.

## The idea

Keep a stack of **indexes** whose answer is not known yet. When a new element `a[i]` arrives, it is the "next greater" element for every index on the stack with a smaller value, so pop them and record `i` as their answer. Then push `i`. Each index is pushed once and popped once, so the whole pass is O(n).

For next greater, the values on the stack are non-increasing from bottom to top (a decreasing stack).

## When to use it

- "Next warmer day", "next greater element", "stock span", "how far until a bigger value".
- Sums over subarray minimums or maximums (each element's span of influence).

## Step by step

1. `Deque<Integer> st = new ArrayDeque<>()`.
2. For i from 0 to n - 1: `while (!st.isEmpty() && a[st.peek()] < a[i])`: `j = st.pop(); answer[j] = i` (or `i - j`).
3. `st.push(i)`.
4. Indexes still on the stack have no greater element (-1 or 0).
5. Circular array: loop i from 0 to 2n - 1 using `i % n`, but only push while `i < n`.

## Loop condition and pointer moves

- Pop while the top is **smaller** for "strictly greater"; pop while **smaller or equal** for "greater or equal".
- Store indexes, not values, so you can compute distances.

## Java template

```java
int n = a.length;
int[] nextGreater = new int[n];
Arrays.fill(nextGreater, -1);
Deque<Integer> st = new ArrayDeque<>(); // FIXED label: values non-increasing bottom -> top
for (int i = 0; i < n; i++) {
    while (!st.isEmpty() && a[st.peek()] < a[i]) {
        nextGreater[st.pop()] = i;
    }
    st.push(i);
}
// Next smaller: flip the comparison.
// Contribution of i as a strict minimum, with duplicates given to the left index:
// left = nearest index with a[left] < a[i]   (pop while a[stack] >= a[i])
// right = nearest index with a[right] <= a[i] (pop while a[stack] > a[i])
// span count = (i - left) * (right - i)
// Circular next greater: for (int i = 0; i < 2 * n; i++) { int idx = i % n; ... }
// Push idx only when i < n.
```

## Worked trace

Input: `a = [2, 1, 5, 3]`

| Move | State after the move |
|---|---|
| i=0 | stack [0] |
| i=1 | a[0]=2 < 1? no · stack [0,1] (values 2,1: non-increasing) |
| i=2 | pop 1 → ng[1]=2 · pop 0 → ng[0]=2 · stack [2] |
| i=3 | stack [2,3] · leftovers get −1 → ng = [2,2,−1,−1] |

## Common mistakes

- Pushing values instead of indexes.
- Duplicates in "sum of subarray minimums": one side must be strict and the other non-strict, or equal minimums are counted twice.
- Storing values, so you cannot compute a distance. Circular arrays: scan 2n and use i % n, and do not push the second copy.

## Complexity

O(n) time, O(n) memory.

## Mutation to practise after the questions

You need the sum of subarray minimums. The nearest strictly-smaller indexes on both sides give the span where i is the minimum. Watch duplicates: one side strict, the other side lenient, or you double-count equal mins.

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [Daily Temperatures](DailyTemperatures.java) | Medium | For each day, how many days until a strictly warmer temperature. The distance is index - popped index. | O(n) time |
| 2 | [Online Stock Span](OnlineStockSpan.java) | Medium | Price today spans backward while prices are less or equal. This is previous-greater-or-equal, maintained across calls. One stack lives on the object. | O(1) amortized per call |
| 3 | [Next Greater Element II](NextGreaterElementII.java) | Medium | Circular array. Next strictly greater, or -1. Scan the array twice. Do not push indexes from the second pass. | O(n) time |
| 4 | [Sum of Subarray Minimums](SumOfSubarrayMinimums.java) | Medium | Sum, over every subarray, of its minimum. Mod 1e9+7. Each index contributes a[i] times the number of subarrays in which it is the chosen minimum. Settle the duplicate rule before coding. | O(n) time |
