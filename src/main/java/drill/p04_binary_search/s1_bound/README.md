# Binary search > Boundary on an index

> **Signal:** The array is sorted, or you can treat a matrix as a sorted virtual array. You want the first or last position that qualifies.  
> **Invariant (say this before you code):** pred(mid) true means the answer is in [lo, mid]. False means it is in (mid, hi].

## The idea

Binary search finds the **first index where a condition becomes true**, when the condition is false, false, ..., false, true, true, ..., true across the array. Look at the middle: if the condition is true there, the answer is at mid or to the left; if false, the answer is strictly to the right. Each step halves the range.

Think in terms of "first true", not "find the target", and the edge cases mostly disappear.

## When to use it

- A sorted array, and you want the first index with `a[i] >= x` (lower bound), the first `a[i] > x` (upper bound), the insert position, or the first and last copy of x.
- A matrix you can read as one sorted array (index mid maps to row `mid / cols`, column `mid % cols`).

## Step by step

1. `lo = 0`, `hi = n` (hi is **exclusive**: "no index qualifies" is represented by n).
2. `while (lo < hi)`: `mid = lo + (hi - lo) / 2`.
3. If `cond(mid)`: `hi = mid` (mid might be the answer, so keep it).
4. Else: `lo = mid + 1` (mid is definitely not the answer).
5. When the loop ends, `lo == hi` is the first index where cond is true (or n).

## Loop condition and pointer moves

- **`while (lo < hi)` with `hi = mid` and `lo = mid + 1`**: this is the "first true" form used here. It always terminates, because the range shrinks every step.
- **`while (lo <= hi)` with `hi = mid - 1` and `lo = mid + 1`**: this is the "find exactly x" form; it returns inside the loop when it finds x. Do not mix the two forms.
- `mid = lo + (hi - lo) / 2` avoids overflow of `lo + hi`.
- Last index with `a[i] <= x` = (first index with `a[i] > x`) - 1.

## Java template

```java
// First index with a[i] >= target. hi is exclusive. Returns n if none.
int lo = 0, hi = a.length;
while (lo < hi) {
    int mid = lo + (hi - lo) / 2;
    if (a[mid] >= target) hi = mid;
    else lo = mid + 1;
}
// Last index with a[i] <= target: search first index with a[i] > target, then subtract 1.
// 2D matrix, each row sorted and row-start > previous row-end:
// index mid maps to a[mid / cols][mid % cols]. Same loop, hi = rows * cols.
```

## Worked trace

Input: `a = [1, 3, 3, 5], first index with a[i] ≥ 3`

| Move | State after the move |
|---|---|
| lo=0, hi=4, mid=2 | a[2]=3 ≥ 3 → hi=2 (answer in [0,2]) |
| lo=0, hi=2, mid=1 | a[1]=3 ≥ 3 → hi=1 |
| lo=0, hi=1, mid=0 | a[0]=1 < 3 → lo=1 |
| lo == hi == 1 | boundary is index 1 |

## Common mistakes

- Mixing `<=` with `hi = mid`, which can loop forever when lo == hi.
- Returning hi - 1 or lo + 1 "to fix" an off-by-one. Fix the condition instead.
- Finding one copy of x and then scanning outward: that is O(n) in the worst case.
- lo <= hi with mid + 1 and mid - 1 on the wrong branches, which skips the boundary or loops forever when lo == mid.

## Complexity

O(log n) time, O(1) memory.

## Mutation to practise after the questions

Equals are allowed on both sides of a rotation, so a[mid] == a[hi] no longer tells you which half is sorted. That is the rotated subpattern, not this one.

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [Search Insert Position](SearchInsertPosition.java) | Easy | Sorted array. Return the index of target or the index where it should be inserted. That is the lower bound. | O(log n) time |
| 2 | [Find First and Last Position](FirstAndLastPosition.java) | Medium | Sorted array with duplicates. Return the first and last index of target, or [-1, -1]. Two bounds, not one scan outward from a random match. | O(log n) time |
| 3 | [Search a 2D Matrix](SearchA2DMatrix.java) | Medium | Rows are sorted and the first cell of each row is greater than the last cell of the previous row. Treat it as one sorted array of rows * cols. | O(log (nm)) time |
| 4 | [Single Element in a Sorted Array](SingleElementInSortedArray.java) | Medium | Every value appears twice except one. Pairs start at even indexes before the single element and at odd indexes after it. The predicate is whether the pair alignment is already broken. | O(log n) time |
