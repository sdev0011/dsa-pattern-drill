# 1. Two pointers

**When you see this:** Sorted pair, palindrome, or both ends of a range, and one side can be discarded forever.

## The shared shape

```java
// Move only the pointer that restores the invariant.
// Discarded side must be provably useless.
int l = 0, r = n - 1;
while (l < r) {
    if (needLarger(l, r)) l++;
    else if (needSmaller(l, r)) r--;
    else { record(l, r); l++; r--; }
}
```

## Which subpattern?

Use **opposite ends** when the array is sorted (or you are comparing both ends of a range) and the answer is a pair (l, r). Use **read / write** when you filter or compact one array in place, left to right. Use **k-sum** when you need 3 or 4 numbers: sort, fix the outer ones with loops, then run opposite ends on the rest.

| Subpattern | Reach for it when |
|---|---|
| [Opposite ends](s1_opposite/README.md) | A sorted array, or a range where the answer is some (l, r) and moving one end only gets worse. |
| [Read / write pointer](s2_write/README.md) | Keep a subset of the array in place, stable, in one left-to-right pass. |
| [k-sum after sorting](s3_ksum/README.md) | k numbers sum to a target, output must be unique, and you may sort. |

## Recognition check

> Sorted ints. Return the pair of indexes that sums to a target. Extra memory must stay constant.

<details><summary>Answer</summary>

A hash map is the unsorted Two Sum. The sorted constraint plus constant memory is the opposite-ends pointer.

</details>

Work through the subpattern folders in order. Each one has its own README with the template, then four questions.
