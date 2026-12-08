# 2. Sliding window

**When you see this:** A contiguous subarray or substring, and the window only grows on the right and shrinks on the left.

## The shared shape

```java
int l = 0;
for (int r = 0; r < n; r++) {
    add(a[r]);
    while (invalid()) remove(a[l++]);
    // longest valid window: update HERE
    // shortest valid window: shrink while valid, update INSIDE that loop
}
```

## Which subpattern?

Use a **fixed** window when the length k is given. Use **shrink until valid** for the longest or shortest segment whose state (distinct count, sum, coverage) must stay within a bound. Use **exactly k = atMost(k) - atMost(k - 1)** when you must **count** subarrays with exactly k of something.

| Subpattern | Reach for it when |
|---|---|
| [Fixed length](s1_fixed/README.md) | The window length is given as k. Nothing is shrunk by a predicate; the left side falls off exactly k steps later. |
| [Shrink until valid](s2_shrink/README.md) | Longest or shortest contiguous segment whose running state (distinct count, sum, coverage) crosses a bound. |
| [Exactly k via atMost](s3_exactly/README.md) | Count subarrays or substrings with exactly k of something (distinct values, odd numbers, sum of 0/1). |

## Recognition check

> Longest substring that contains at most k distinct characters.

<details><summary>Answer</summary>

Contiguous, and growing the right end only adds information you can undo from the left. That is a shrink window.

</details>

Work through the subpattern folders in order. Each one has its own README with the template, then four questions.
