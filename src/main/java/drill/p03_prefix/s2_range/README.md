# Prefix and difference > Built prefix for queries

> **Signal:** The array is fixed, then you answer many range sums, or a value is the product of everything except itself.  
> **Invariant (say this before you code):** prefix[i] never includes a[i]. Range logic stays off-by-one free if you keep that convention.

## The idea

Build `prefix` once: `prefix[0] = 0`, `prefix[i + 1] = prefix[i] + a[i]`. Then the sum of a[l..r] inclusive is `prefix[r + 1] - prefix[l]`, an O(1) answer for every query. The same "left part times right part" idea gives Product Except Self: multiply the prefix product from the left by the suffix product from the right.

## When to use it

- The array does not change and you get many range-sum queries.
- "Sum to the left equals sum to the right" (pivot index).
- Product of everything except i, without division.
- 2D: rectangle sums on a fixed matrix.

## Step by step

1. Allocate `n + 1` slots: `prefix[i]` is the sum of the first i elements.
2. Query [l, r]: `prefix[r + 1] - prefix[l]`.
3. 2D: `P[i+1][j+1] = P[i][j+1] + P[i+1][j] - P[i][j] + m[i][j]`. A rectangle is `P[r2+1][c2+1] - P[r1][c2+1] - P[r2+1][c1] + P[r1][c1]`.

## Loop condition and pointer moves

- Keep the "prefix[i] does not include a[i]" convention and the off-by-one errors disappear.
- Build once in the constructor; never rebuild inside a query.

## Java template

```java
long[] prefix = new long[n + 1];
for (int i = 0; i < n; i++) prefix[i + 1] = prefix[i] + a[i];
// sum [l, r] inclusive:
long range = prefix[r + 1] - prefix[l];

// Product except self, no division: prefix products left-to-right,
// then a second pass right-to-left multiplying the suffix.
int[] out = new int[n];
out[0] = 1;
for (int i = 1; i < n; i++) out[i] = out[i - 1] * a[i - 1];
int suffix = 1;
for (int i = n - 1; i >= 0; i--) {
    out[i] *= suffix;
    suffix *= a[i];
}
```

## Worked trace

Input: `a = [2, 4, 1, 3]`

| Move | State after the move |
|---|---|
| build | prefix = [0, 2, 6, 7, 10] |
| sum [1,2] | prefix[3] − prefix[1] = 7 − 2 = 5  (4 + 1) |
| left pass | out = [1, 2, 8, 8]  (product of everything left) |
| right pass | out = [12, 6, 24, 8]  (× suffix 12, 3, 3, 1) |

## Common mistakes

- Building the prefix inside every query (O(n) per query).
- In 2D, forgetting to add back the corner that was subtracted twice.
- Using this when the array is **updated** between queries; that needs a Fenwick or segment tree.
- Building the prefix inside each query. One build, then each query is O(1).

## Complexity

O(n) build, O(1) per query. O(n) memory (O(rows * cols) in 2D).

## Mutation to practise after the questions

Updates arrive between queries. A flat prefix is stale after the first write. Say Fenwick or segment tree, and stop.

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [Range Sum Query Immutable](RangeSumQueryImmutable.java) | Easy | Many calls for the sum of [l, r] on a fixed array. Build once. | O(n) build, O(1) query |
| 2 | [Find Pivot Index](FindPivotIndex.java) | Easy | Index where the sum strictly left equals the sum strictly right. One prefix, check left == total - left - a[i]. | O(n) time |
| 3 | [Product of Array Except Self](ProductOfArrayExceptSelf.java) | Medium | No division. out[i] is the product of every element except a[i]. Zeros must work. | O(n) time, O(1) extra besides the output |
| 4 | [Range Sum Query 2D Immutable](RangeSumQuery2D.java) | Medium | Same idea on a matrix. prefix[r + 1][c + 1] includes the rectangle from (0,0). Subtract the two overhangs and add back the double-subtracted corner. | O(nm) build, O(1) query |
