# 7. Monotonic stack and deque

**Signal.** Next greater or smaller, the span where an element is the min or max, a histogram rectangle, or the max of every window of length k.

```java
// Store indexes, not values.
// The stack stays sorted by value.
// When a[i] arrives, every index it dominates can never be the answer again: pop it.
Deque<Integer> st = new ArrayDeque<>();
```

## 7.1 Next greater or smaller

- **Signal:** For each index, the nearest position on one side that is strictly greater or smaller.
- **Invariant:** FIXED: For next greater, values on the stack are non-increasing from bottom to top (a decreasing stack). Everything still on the stack has no next greater yet.
- **Pitfall:** Storing values, so you cannot compute a distance. Circular arrays: scan 2n and use i % n, and do not push the second copy.
- **Mutation:** You need the sum of subarray minimums. The nearest strictly-smaller indexes on both sides give the span where i is the minimum. Watch duplicates: one side strict, the other side lenient, or you double-count equal mins.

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

Trace: `a = [2, 1, 5, 3]`

| move | state |
|---|---|
| i=0 | stack [0] |
| i=1 | a[0]=2 < 1? no · stack [0,1] (values 2,1: non-increasing) |
| i=2 | pop 1 → ng[1]=2 · pop 0 → ng[0]=2 · stack [2] |
| i=3 | stack [2,3] · leftovers get −1 → ng = [2,2,−1,−1] |

Drills:

- [Daily Temperatures](../../src/main/java/drill/p07_monotonic/s1_next/DailyTemperatures.java) (Medium): O(n) time
- [Online Stock Span](../../src/main/java/drill/p07_monotonic/s1_next/OnlineStockSpan.java) (Medium): O(1) amortized per call
- [Next Greater Element II](../../src/main/java/drill/p07_monotonic/s1_next/NextGreaterElementII.java) (Medium): O(n) time
- [Sum of Subarray Minimums](../../src/main/java/drill/p07_monotonic/s1_next/SumOfSubarrayMinimums.java) (Medium): O(n) time

## 7.2 Histogram rectangle

- **Signal:** Largest rectangle inside a histogram, or inside a binary matrix by treating each row as a histogram.
- **Invariant:** A sentinel 0 at the end flushes the stack. When you pop a bar, it is the shortest bar of a rectangle that extends from the new stack top to the current index, exclusive.
- **Pitfall:** Popping with >= on both directions and splitting equal bars so the full width is never seen. The sentinel form with a strict > pop computes the max area once, correctly, including duplicates.
- **Mutation:** The histogram is circular. A sentinel at the end is the wrong close. Run the linear algorithm on a conceptual 2n copy and only accept rectangles that do not wrap past n, or the area will use the same bar twice.

```java
int n = h.length;
int[] a = Arrays.copyOf(h, n + 1); // a[n] == 0 flushes the stack
Deque<Integer> st = new ArrayDeque<>();
int best = 0;
for (int i = 0; i <= n; i++) {
    while (!st.isEmpty() && a[st.peek()] > a[i]) {
        int height = a[st.pop()];
        int width = st.isEmpty() ? i : i - st.peek() - 1;
        best = Math.max(best, height * width);
    }
    st.push(i);
}
// Binary matrix: for each row, height[c] = 0 if the cell is 0,
// else height[c] + 1 from the previous row. Run the histogram on each row.
```

Trace: `h = [2, 1, 2] + sentinel 0`

| move | state |
|---|---|
| i=1 (1) | pop bar 2 · width 1 · area 2 |
| i=2 (2) | push · stack [1,2] |
| i=3 (0) | pop bar 2 · width 3−1−1 = 1 · area 2 |
| … | pop bar 1 · stack empty, width 3 · area 3 · best 3 |

Drills:

- [Largest Rectangle in Histogram](../../src/main/java/drill/p07_monotonic/s2_hist/LargestRectangleInHistogram.java) (Hard): O(n) time
- [Maximal Rectangle](../../src/main/java/drill/p07_monotonic/s2_hist/MaximalRectangle.java) (Hard): O(rows * cols) time
- [Sum of Subarray Ranges](../../src/main/java/drill/p07_monotonic/s2_hist/SumOfSubarrayRanges.java) (Medium): O(n) time
- [Trapping Rain Water, stack pass](../../src/main/java/drill/p07_monotonic/s2_hist/TrappingRainWaterStack.java) (Hard): O(n) time

## 7.3 Monotonic deque

- **Signal:** The max or min of every window of length k, in linear time. Or the shortest subarray with sum at least k when values may be negative.
- **Invariant:** The deque holds indexes in the window, and their values are sorted. The front is the answer. An index leaves the front when it falls out of the window, and leaves the back when the new value dominates it.
- **Pitfall:** Popping the front after you insert, so you evict the current index. Drop expired indexes first, then dominate the back, then read the front.
- **Mutation:** Window sum at least k with positive values only. A deque is unnecessary; the shrink window is simpler and you should say that.

> **Choose this, not the neighbour, when...**  
> Choose the deque when the window has a fixed length k and indexes expire from the front.  
> Choose the plain stack when nothing expires and you want the nearest greater/smaller on one side.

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

Trace: `a = [1, 3, −1, −3, 5], k = 3`

| move | state |
|---|---|
| i=1 | 3 dominates 1 → dq [1] |
| i=2 | dq [1,2] · window full → ans 3 |
| i=3 | dq [1,2,3] · ans 3 |
| i=4 | front 1 expired · 5 dominates → dq [4] · ans 5 → [3,3,5] |

Drills:

- [Sliding Window Maximum](../../src/main/java/drill/p07_monotonic/s3_deque/SlidingWindowMaximum.java) (Hard): O(n) time
- [Shortest Subarray with Sum at Least K](../../src/main/java/drill/p07_monotonic/s3_deque/ShortestSubarraySumAtLeastK.java) (Hard): O(n) time
- [Jump Game VI](../../src/main/java/drill/p07_monotonic/s3_deque/JumpGameVI.java) (Medium): O(n) time
- [Constrained Subsequence Sum](../../src/main/java/drill/p07_monotonic/s3_deque/ConstrainedSubsequenceSum.java) (Hard): O(n) time
