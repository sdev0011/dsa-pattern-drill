# 1. Two pointers

**Signal.** Sorted pair, palindrome, or both ends of a range, and one side can be discarded forever.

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

## 1.1 Opposite ends

- **Signal:** A sorted array, or a range where the answer is some (l, r) and moving one end only gets worse.
- **Invariant:** Every index outside [l, r] has already been rejected. The next move shrinks that interval.
- **Pitfall:** Moving both pointers when only one side breaks the condition. For water, advance the shorter side only.
- **Mutation:** Drop the sorted guarantee. The opposite-ends template is no longer valid; say which pattern replaces it.

```java
// Sorted pair (Two Sum II). Array must already be sorted.
int l = 0, r = a.length - 1;
while (l < r) {
    long sum = (long) a[l] + a[r];
    if (sum == target) return new int[] { l, r };
    if (sum < target) l++;
    else r--;
}

// Container: width shrinks every step, so only a taller line can win.
// Advance the shorter side. Equal heights: either side is fine.
int best = 0;
l = 0; r = a.length - 1;
while (l < r) {
    int height = Math.min(a[l], a[r]);
    best = Math.max(best, height * (r - l));
    if (a[l] <= a[r]) l++;
    else r--;
}
```

Trace: `a = [1, 3, 4, 6, 8], target = 10`

| move | state |
|---|---|
| l=0, r=4 | 1 + 8 = 9 < 10 → l++  (index 0 rejected forever) |
| l=1, r=4 | 3 + 8 = 11 > 10 → r--  (index 4 rejected) |
| l=1, r=3 | 3 + 6 = 9 < 10 → l++ |
| l=2, r=3 | 4 + 6 = 10 → return [2, 3] |

Drills:

- [Two Sum II](../../src/main/java/drill/p01_two_pointers/s1_opposite/TwoSumII.java) (Easy): O(n) time, O(1) extra
- [Valid Palindrome](../../src/main/java/drill/p01_two_pointers/s1_opposite/ValidPalindrome.java) (Easy): O(n) time, O(1) extra
- [Container With Most Water](../../src/main/java/drill/p01_two_pointers/s1_opposite/ContainerWithMostWater.java) (Medium): O(n) time, O(1) extra
- [Trapping Rain Water](../../src/main/java/drill/p01_two_pointers/s1_opposite/TrappingRainWater.java) (Hard): O(n) time, O(1) extra

## 1.2 Read / write pointer

- **Signal:** Keep a subset of the array in place, stable, in one left-to-right pass.
- **Invariant:** write <= read. a[0, write) is final. a[read, n) is unread. The middle is garbage.
- **Pitfall:** Overwriting a value you have not read. This form is safe only because write never runs ahead of read.
- **Mutation:** Require the kept elements to preserve order. A swap-from-both-ends partition breaks that; this template does not.

```java
int write = 0;
for (int read = 0; read < a.length; read++) {
    if (keep(a[read])) {
        a[write++] = a[read];
    }
}
// a[0, write) is the kept prefix. Return write if the caller wants the new length.

// At most two copies: keep when write < 2 or a[read] != a[write - 2].
// The array must be sorted for that test.
```

Trace: `keep x != 0, a = [0, 1, 0, 3, 12]`

| move | state |
|---|---|
| read=0 | 0 dropped · write=0 · final a[0,0) = [] |
| read=1 | a[0]=1 · write=1 · final [1] |
| read=2 | 0 dropped · write=1 |
| read=3 | a[1]=3 · write=2 · final [1,3] |
| read=4 | a[2]=12 · write=3 · final [1,3,12]; fill rest with 0 |

Drills:

- [Move Zeroes](../../src/main/java/drill/p01_two_pointers/s2_write/MoveZeroes.java) (Easy): O(n) time, O(1) extra
- [Remove Element](../../src/main/java/drill/p01_two_pointers/s2_write/RemoveElement.java) (Easy): O(n) time, O(1) extra
- [Remove Duplicates from Sorted Array](../../src/main/java/drill/p01_two_pointers/s2_write/RemoveDuplicatesSortedArray.java) (Easy): O(n) time, O(1) extra
- [Remove Duplicates II](../../src/main/java/drill/p01_two_pointers/s2_write/RemoveDuplicatesII.java) (Medium): O(n) time, O(1) extra

## 1.3 k-sum after sorting

- **Signal:** k numbers sum to a target, output must be unique, and you may sort.
- **Invariant:** The outer index is fixed. The inner pair lives strictly to its right. Duplicates are skipped only after a value is chosen, on each loop.
- **Pitfall:** Skipping duplicates before comparing, or adding three ints in a 32-bit sum. Cast the sum to long.
- **Mutation:** Count pairs with sum less than target instead of listing them. The inner loop becomes a count of (r - l), then you move only one side.

```java
Arrays.sort(a);
List<List<Integer>> out = new ArrayList<>();
for (int i = 0; i < a.length; i++) {
    if (i > 0 && a[i] == a[i - 1]) continue;
    int l = i + 1, r = a.length - 1;
    while (l < r) {
        long sum = (long) a[i] + a[l] + a[r];
        if (sum == 0) {
            out.add(List.of(a[i], a[l], a[r]));
            l++; r--;
            while (l < r && a[l] == a[l - 1]) l++;
            while (l < r && a[r] == a[r + 1]) r--;
        } else if (sum < 0) {
            l++;
        } else {
            r--;
        }
    }
}

// 4Sum: one more loop outside, then this block. Still skip duplicates per loop.
// Closest: track the best |sum - target|, same moves.
// Triangles: fix the largest side c, then l = 0, r = c - 1.
// If a[l] + a[r] > a[c], every index in [l, r) also works: add (r - l), then r--.
```

Trace: `sorted a = [-4, -1, -1, 0, 1, 2], target 0`

| move | state |
|---|---|
| i=0 (-4) | every pair to the right sums to at most 3 → sum < 0, l walks off |
| i=1 (-1), l=2, r=5 | -1 - 1 + 2 = 0 → record [-1,-1,2]; l=3, r=4 |
| i=1, l=3, r=4 | -1 + 0 + 1 = 0 → record [-1,0,1]; l > r, stop |
| i=2 (-1) | a[2] == a[1] → skip (duplicate outer value) |
| i=3 (0), l=4, r=5 | 0 + 1 + 2 = 3 > 0 → r--; done. 2 triplets |

Drills:

- [3Sum](../../src/main/java/drill/p01_two_pointers/s3_ksum/ThreeSum.java) (Medium): O(n^2) time, O(1) extra besides the output
- [3Sum Closest](../../src/main/java/drill/p01_two_pointers/s3_ksum/ThreeSumClosest.java) (Medium): O(n^2) time
- [4Sum](../../src/main/java/drill/p01_two_pointers/s3_ksum/FourSum.java) (Medium): O(n^3) time
- [Valid Triangle Number](../../src/main/java/drill/p01_two_pointers/s3_ksum/ValidTriangleNumber.java) (Medium): O(n^2) time
