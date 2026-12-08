# 4. Binary search

**Signal.** A predicate stays false then stays true (or the reverse) across a sorted index or a numeric answer.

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

## 4.1 Boundary on an index

- **Signal:** The array is sorted, or you can treat a matrix as a sorted virtual array. You want the first or last position that qualifies.
- **Invariant:** pred(mid) true means the answer is in [lo, mid]. False means it is in (mid, hi].
- **Pitfall:** lo <= hi with mid + 1 and mid - 1 on the wrong branches, which skips the boundary or loops forever when lo == mid.
- **Mutation:** Equals are allowed on both sides of a rotation, so a[mid] == a[hi] no longer tells you which half is sorted. That is the rotated subpattern, not this one.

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

Trace: `a = [1, 3, 3, 5], first index with a[i] ≥ 3`

| move | state |
|---|---|
| lo=0, hi=4, mid=2 | a[2]=3 ≥ 3 → hi=2 (answer in [0,2]) |
| lo=0, hi=2, mid=1 | a[1]=3 ≥ 3 → hi=1 |
| lo=0, hi=1, mid=0 | a[0]=1 < 3 → lo=1 |
| lo == hi == 1 | boundary is index 1 |

Drills:

- [Search Insert Position](../../src/main/java/drill/p04_binary_search/s1_bound/SearchInsertPosition.java) (Easy): O(log n) time
- [Find First and Last Position](../../src/main/java/drill/p04_binary_search/s1_bound/FirstAndLastPosition.java) (Medium): O(log n) time
- [Search a 2D Matrix](../../src/main/java/drill/p04_binary_search/s1_bound/SearchA2DMatrix.java) (Medium): O(log (nm)) time
- [Single Element in a Sorted Array](../../src/main/java/drill/p04_binary_search/s1_bound/SingleElementInSortedArray.java) (Medium): O(log n) time

## 4.2 Search on the answer

- **Signal:** Minimize or maximize a number, and once a value is feasible every value on one side of it is feasible too.
- **Invariant:** If the problem asks for the minimum feasible value, pred(mid) true shrinks hi to mid. The check itself is a greedy scan, not another binary search.
- **Pitfall:** Searching the array index when the thing that is sorted is the capacity, the speed, or the max sum. Also using an exclusive range and then returning hi - 1.
- **Mutation:** The feasibility check is no longer monotonic. Binary search is invalid; say so before writing code.

> **Choose this, not the neighbour, when...**  
> Choose search-on-answer when feasibility is monotonic in a single number and a greedy check is O(n): O(n log range).  
> Choose DP when the choice of where to cut changes future options and no single number orders feasibility; at n = 1e5 the O(n²m) DP will not pass.

```java
// Minimize the smallest feasible capacity. pred is monotonic.
long lo = minPossible, hi = maxPossible; // inclusive
while (lo < hi) {
    long mid = lo + (hi - lo) / 2;
    if (feasible(mid)) hi = mid;
    else lo = mid + 1;
}
return lo;

// Ship packages in order, capacity cap, at most D days:
// walk the array, open a new day when the next weight does not fit.
// feasible iff daysUsed <= D. minPossible = max weight, maxPossible = sum.
```

Trace: `weights [3,2,2,4,1,4], D = 3, lo=4, hi=16`

| move | state |
|---|---|
| mid=10 | days 2 ≤ 3 → feasible, hi=10 |
| mid=7 | days 3 → feasible, hi=7 |
| mid=5 | days 4 > 3 → lo=6 |
| mid=6 | days 3 → hi=6 · lo == hi → capacity 6 |

Drills:

- [Koko Eating Bananas](../../src/main/java/drill/p04_binary_search/s2_answer/KokoEatingBananas.java) (Medium): O(n log S) time
- [Capacity To Ship Packages](../../src/main/java/drill/p04_binary_search/s2_answer/CapacityToShipPackages.java) (Medium): O(n log SUM) time
- [Split Array Largest Sum](../../src/main/java/drill/p04_binary_search/s2_answer/SplitArrayLargestSum.java) (Hard): O(n log SUM) time
- [Aggressive Cows / lockers on a line](../../src/main/java/drill/p04_binary_search/s2_answer/AggressiveCows.java) (Hard): O(n log DIST) time

## 4.3 Rotated, peak, one-sided

- **Signal:** The sorted order is broken in one place, or a mountain says the peak is on the rising side.
- **Invariant:** Compare against the end you have not thrown away (a[hi]), not against a neighbor you already discarded. If a[mid] > a[hi], the minimum is strictly right of mid.
- **Pitfall:** Duplicates: a[mid] == a[hi] does not identify a side. Shrink hi by one. That costs linear time on all-equal input, which is the honest bound.
- **Mutation:** Two rotations, or an unsorted array that merely has a local peak. The half-selection proof is gone.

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

Trace: `a = [4, 5, 1, 2, 3]`

| move | state |
|---|---|
| lo=0, hi=4, mid=2 | a[2]=1 < a[4]=3 → min in [0,2], hi=2 |
| lo=0, hi=2, mid=1 | a[1]=5 > a[2]=1 → min right of mid, lo=2 |
| lo == hi == 2 | pivot index 2, minimum 1 |

Drills:

- [Find Minimum in Rotated Sorted Array](../../src/main/java/drill/p04_binary_search/s3_rotated/FindMinimumInRotatedSortedArray.java) (Medium): O(log n) time
- [Search in Rotated Sorted Array](../../src/main/java/drill/p04_binary_search/s3_rotated/SearchInRotatedSortedArray.java) (Medium): O(log n) time
- [Find Peak Element](../../src/main/java/drill/p04_binary_search/s3_rotated/FindPeakElement.java) (Medium): O(log n) time
- [Find Minimum in Rotated Sorted Array II](../../src/main/java/drill/p04_binary_search/s3_rotated/FindMinimumInRotatedSortedArrayII.java) (Hard): O(log n) typical, O(n) worst
