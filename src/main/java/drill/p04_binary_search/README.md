# 4. Binary search

**When you see this:** A predicate stays false then stays true (or the reverse) across a sorted index or a numeric answer.

## The shared shape

```java
// lo inclusive, hi exclusive, or both inclusive — pick one and do not mix.
// This form finds the first index where pred(mid) is true.
while (lo < hi) {
    int mid = lo + (hi - lo) / 2;
    if (pred(mid)) hi = mid;
    else lo = mid + 1;
}
// lo == hi is the boundary
```

## Which subpattern?

Use a **boundary on an index** when the array is sorted and you want the first or last position that satisfies a condition. Use **search on the answer** when the array is not what is sorted but the answer is a number, and "is X feasible?" switches from false to true once. Use the **rotated / peak** variants when sorted order is broken in one place.

| Subpattern | Reach for it when |
|---|---|
| [Boundary on an index](s1_bound/README.md) | The array is sorted, or you can treat a matrix as a sorted virtual array. You want the first or last position that qualifies. |
| [Search on the answer](s2_answer/README.md) | Minimize or maximize a number, and once a value is feasible every value on one side of it is feasible too. |
| [Rotated, peak, one-sided](s3_rotated/README.md) | The sorted order is broken in one place, or a mountain says the peak is on the rising side. |

## Recognition check

> Packages in a line must ship in order within D days. Minimize the ship capacity.

<details><summary>Answer</summary>

You are not searching an index. Capacity is monotonic: if a capacity works, every larger one works. The check is a greedy day count.

</details>

Work through the subpattern folders in order. Each one has its own README with the template, then four questions.
