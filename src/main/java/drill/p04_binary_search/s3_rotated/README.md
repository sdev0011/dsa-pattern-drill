# Binary search > Rotated, peak, one-sided

> **Signal:** The sorted order is broken in one place, or a mountain says the peak is on the rising side.  
> **Invariant (say this before you code):** Compare against the end you have not thrown away (a[hi]), not against a neighbor you already discarded. If a[mid] > a[hi], the minimum is strictly right of mid.

## The idea

A rotated sorted array is two sorted runs glued together, for example [4,5,6,7,0,1,2]. Compare `a[mid]` with `a[hi]`, the right end you still trust. If `a[mid] > a[hi]`, the drop (and the minimum) is to the right of mid. Otherwise mid is in the right-hand sorted run and the minimum is at mid or to its left.

A peak works the same way with a different rule: if `a[mid] < a[mid + 1]` you are on a rising slope, so a peak must be to the right.

## When to use it

- A sorted array that was rotated; you want its minimum or a target in it.
- "Find a peak" in an array whose neighbours are never equal (it does not need to be sorted).

## Step by step

1. `lo = 0`, `hi = n - 1` (both inclusive here).
2. `while (lo < hi)`: `mid = lo + (hi - lo) / 2`.
3. Minimum: if `a[mid] > a[hi]`, `lo = mid + 1`; else if `a[mid] < a[hi]`, `hi = mid`; else (duplicates only) `hi--`.
4. Peak: if `a[mid] < a[mid + 1]`, `lo = mid + 1`; else `hi = mid`.
5. Answer is `lo`. To search a target: find the pivot, then binary search the half that can contain it.

## Loop condition and pointer moves

- `while (lo < hi)`, and compare with `a[hi]`, not `a[lo]`: comparing with a[lo] fails when the array is not rotated at all.
- For a peak, `mid + 1` is safe because `mid < hi` inside the loop.

## Java template

```java
// Minimum in a rotated sorted array. lo..hi inclusive.
int lo = 0, hi = a.length - 1;
while (lo < hi) {
    int mid = lo + (hi - lo) / 2;
    if (a[mid] > a[hi]) lo = mid + 1;
    else if (a[mid] < a[hi]) hi = mid;
    else hi--; // duplicates only
}
// lo is the pivot. Binary-search [0, pivot) and [pivot, n) for a target.

// Peak (a neighbor is always strictly different, or you may return any peak):
lo = 0; hi = a.length - 1;
while (lo < hi) {
    int mid = lo + (hi - lo) / 2;
    if (a[mid] < a[mid + 1]) lo = mid + 1;
    else hi = mid;
}
```

## Worked trace

Input: `a = [4, 5, 1, 2, 3]`

| Move | State after the move |
|---|---|
| lo=0, hi=4, mid=2 | a[2]=1 < a[4]=3 → min in [0,2], hi=2 |
| lo=0, hi=2, mid=1 | a[1]=5 > a[2]=1 → min right of mid, lo=2 |
| lo == hi == 2 | pivot index 2, minimum 1 |

## Common mistakes

- Comparing with a neighbour you already threw away.
- With duplicates, `a[mid] == a[hi]` tells you nothing. Shrink `hi` by one; the worst case becomes O(n), and you should say so.
- Duplicates: a[mid] == a[hi] does not identify a side. Shrink hi by one. That costs linear time on all-equal input, which is the honest bound.

## Complexity

O(log n) time (O(n) worst case with duplicates), O(1) memory.

## Mutation to practise after the questions

Two rotations, or an unsorted array that merely has a local peak. The half-selection proof is gone.

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [Find Minimum in Rotated Sorted Array](FindMinimumInRotatedSortedArray.java) | Medium | Distinct values, rotated once. Return the minimum. Compare mid with hi. | O(log n) time |
| 2 | [Search in Rotated Sorted Array](SearchInRotatedSortedArray.java) | Medium | Distinct values. Return the index of target or -1. Find the pivot, then search the side whose range contains target. One loop that decides which half is sorted is the same idea. | O(log n) time |
| 3 | [Find Peak Element](FindPeakElement.java) | Medium | Any index strictly greater than its neighbors. A rising mid means the peak is to the right. The array may be unsorted; the slope is what is monotonic. | O(log n) time |
| 4 | [Find Minimum in Rotated Sorted Array II](FindMinimumInRotatedSortedArrayII.java) | Hard | Duplicates allowed. When a[mid] == a[hi], you cannot pick a side. Shrink hi. State the worst-case complexity out loud. | O(log n) typical, O(n) worst |
