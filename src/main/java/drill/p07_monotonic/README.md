# 7. Monotonic stack and deque

**When you see this:** Next greater or smaller, the span where an element is the min or max, a histogram rectangle, or the max of every window of length k.

## The shared shape

```java
// Store indexes, not values.
// The stack stays sorted by value.
// When a[i] arrives, every index it dominates can never be the answer again: pop it.
Deque<Integer> st = new ArrayDeque<>();
```

## Which subpattern?

**Next greater / smaller** (a stack) for the nearest bigger or smaller element on one side. **Histogram** (a stack plus a sentinel) for the largest rectangle, or for the span where a bar is the minimum. **Monotonic deque** for the max or min of every window of fixed size k, or for prefix tricks with negative numbers.

| Subpattern | Reach for it when |
|---|---|
| [Next greater or smaller](s1_next/README.md) | For each index, the nearest position on one side that is strictly greater or smaller. |
| [Histogram rectangle](s2_hist/README.md) | Largest rectangle inside a histogram, or inside a binary matrix by treating each row as a histogram. |
| [Monotonic deque](s3_deque/README.md) | The max or min of every window of length k, in linear time. Or the shortest subarray with sum at least k when values may be negative. |

## Recognition check

> For each day, how many days until a strictly warmer temperature? n is 100,000.

<details><summary>Answer</summary>

Next greater element. A stack of indexes in increasing temperature. Each index is pushed and popped once.

</details>

Work through the subpattern folders in order. Each one has its own README with the template, then four questions.
