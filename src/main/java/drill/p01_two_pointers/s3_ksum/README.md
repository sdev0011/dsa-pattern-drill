# Two pointers > k-sum after sorting

> **Signal:** k numbers sum to a target, output must be unique, and you may sort.  
> **Invariant (say this before you code):** The outer index is fixed. The inner pair lives strictly to its right. Duplicates are skipped only after a value is chosen, on each loop.

## The idea

To find 3 numbers that sum to a target: **sort** the array, fix the first number with a loop index `i`, then find the other two in the part to the right of `i` with the opposite-ends two-pointer search. For 4 numbers, add one more outer loop. Each extra number adds one loop level, so 3Sum is O(n^2) and 4Sum is O(n^3).

Duplicates are the main difficulty. Because the array is sorted, equal values sit next to each other, so you skip them by comparing with the neighbour.

## When to use it

- "Find all unique triplets / quadruplets that sum to X."
- "Closest sum to target", or "count triplets with sum < target".
- Counting triangles (fix the largest side, then count pairs).

## Step by step

1. Sort the array.
2. `for i`: skip if `i > 0 && a[i] == a[i - 1]` (this value was already used as the first number).
3. `l = i + 1`, `r = n - 1`, then run opposite ends on `a[i] + a[l] + a[r]`.
4. On a match: record it, then `l++` and `r--`, and move l past copies of the value just used (and r too).
5. Too small: `l++`. Too big: `r--`.

## Loop condition and pointer moves

- Inner `while (l < r)`: the two remaining numbers must be at different indexes.
- Skip duplicates **after** a match or after choosing `i`, never before you have compared, or you will skip valid answers.
- Counting variant: if `a[l] + a[r] > a[c]` in a sorted array, then every index from l to r - 1 also works with r, so add `r - l` at once and do `r--`.

## Java template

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

## Worked trace

Input: `sorted a = [-4, -1, -1, 0, 1, 2], target 0`

| Move | State after the move |
|---|---|
| i=0 (-4) | every pair to the right sums to at most 3 → sum < 0, l walks off |
| i=1 (-1), l=2, r=5 | -1 - 1 + 2 = 0 → record [-1,-1,2]; l=3, r=4 |
| i=1, l=3, r=4 | -1 + 0 + 1 = 0 → record [-1,0,1]; l > r, stop |
| i=2 (-1) | a[2] == a[1] → skip (duplicate outer value) |
| i=3 (0), l=4, r=5 | 0 + 1 + 2 = 3 > 0 → r--; done. 2 triplets |

## Common mistakes

- Skipping duplicates at the wrong time, which loses answers or produces repeated ones.
- An int overflow in a 4-number sum. Use `long`.
- Sorting the caller's array when the question says not to modify it. Clone first if needed.
- Skipping duplicates before comparing, or adding three ints in a 32-bit sum. Cast the sum to long.

## Complexity

3Sum O(n^2), 4Sum O(n^3), plus O(n log n) for the sort. O(1) extra besides the output.

## Mutation to practise after the questions

Count pairs with sum less than target instead of listing them. The inner loop becomes a count of (r - l), then you move only one side.

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [3Sum](ThreeSum.java) | Medium | Ints may be negative. Return unique triplets that sum to 0. | O(n^2) time, O(1) extra besides the output |
| 2 | [3Sum Closest](ThreeSumClosest.java) | Medium | Return the sum of three values closest to target, not the triplet. Same moves, track the best absolute gap. | O(n^2) time |
| 3 | [4Sum](FourSum.java) | Medium | Unique quadruplets that sum to target. One extra outer loop around 3Sum. Skip duplicates on every index. | O(n^3) time |
| 4 | [Valid Triangle Number](ValidTriangleNumber.java) | Medium | Count triplets that can be the sides of a triangle. Fix the largest side, then count pairs in one inner scan. | O(n^2) time |
