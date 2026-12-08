# 3. Prefix and difference

**Signal.** Subarray sums, many range queries, or many range updates. Negatives do not break a prefix; they do break a shrink window.

```java
// prefix[0] = 0; prefix[i + 1] = prefix[i] + a[i]
// sum of [l, r] inclusive = prefix[r + 1] - prefix[l]
// count of prefixes: query (prefix - k) BEFORE inserting prefix
// range add [l, r] by v: diff[l] += v; diff[r + 1] -= v; then prefix-sum the diff
```

## 3.1 Prefix plus hashmap

- **Signal:** Count or find a subarray whose sum (or sum mod k, or balance of 0 and 1) equals a target. Values may be negative.
- **Invariant:** The map stores prefixes strictly before the current index. The empty prefix 0 is inserted before the loop.
- **Pitfall:** Inserting the current prefix before the query, which makes a subarray see itself. For mod k, Java's % is negative; normalize with (x % k + k) % k.
- **Mutation:** All values are positive and you want the shortest subarray with sum >= k. Drop the map; use a shrink window.

> **Choose this, not the neighbour, when...**  
> Choose the prefix map when values can be negative, or the question counts subarrays with an exact sum, remainder, or balance.  
> Choose the shrink window when values are positive and you want a longest or shortest segment: it is O(1) memory.

```java
Map<Long, Integer> seen = new HashMap<>();
seen.put(0L, 1);
long prefix = 0, count = 0;
for (int x : a) {
    prefix += x;
    count += seen.getOrDefault(prefix - target, 0);
    seen.merge(prefix, 1, Integer::sum);
}

// Sum divisible by k: key is the normalized prefix % k, query the same residue.
// Equal number of 0s and 1s: map 0 -> -1, then subarray sum 0.
```

Trace: `a = [1, 2, -1, 1], target = 2, seen = {0:1}`

| move | state |
|---|---|
| x=1, p=1 | query p−2 = −1 → 0 · insert 1 |
| x=2, p=3 | query 1 → 1 (that is [2]) · count 1 · insert 3 |
| x=−1, p=2 | query 0 → 1 (that is [1,2,−1]) · count 2 · insert 2 |
| x=1, p=3 | query 1 → 1 (that is [2,−1,1]) · count 3 |

Drills:

- [Subarray Sum Equals K](../../src/main/java/drill/p03_prefix/s1_hash/SubarraySumEqualsK.java) (Medium): O(n) time, O(n) memory
- [Continuous Subarray Sum](../../src/main/java/drill/p03_prefix/s1_hash/ContinuousSubarraySum.java) (Medium): O(n) time
- [Contiguous Array](../../src/main/java/drill/p03_prefix/s1_hash/ContiguousArray.java) (Medium): O(n) time
- [Subarray Sums Divisible by K](../../src/main/java/drill/p03_prefix/s1_hash/SubarraySumsDivisibleByK.java) (Medium): O(n) time

## 3.2 Built prefix for queries

- **Signal:** The array is fixed, then you answer many range sums, or a value is the product of everything except itself.
- **Invariant:** prefix[i] never includes a[i]. Range logic stays off-by-one free if you keep that convention.
- **Pitfall:** Building the prefix inside each query. One build, then each query is O(1).
- **Mutation:** Updates arrive between queries. A flat prefix is stale after the first write. Say Fenwick or segment tree, and stop.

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

Trace: `a = [2, 4, 1, 3]`

| move | state |
|---|---|
| build | prefix = [0, 2, 6, 7, 10] |
| sum [1,2] | prefix[3] − prefix[1] = 7 − 2 = 5  (4 + 1) |
| left pass | out = [1, 2, 8, 8]  (product of everything left) |
| right pass | out = [12, 6, 24, 8]  (× suffix 12, 3, 3, 1) |

Drills:

- [Range Sum Query Immutable](../../src/main/java/drill/p03_prefix/s2_range/RangeSumQueryImmutable.java) (Easy): O(n) build, O(1) query
- [Find Pivot Index](../../src/main/java/drill/p03_prefix/s2_range/FindPivotIndex.java) (Easy): O(n) time
- [Product of Array Except Self](../../src/main/java/drill/p03_prefix/s2_range/ProductOfArrayExceptSelf.java) (Medium): O(n) time, O(1) extra besides the output
- [Range Sum Query 2D Immutable](../../src/main/java/drill/p03_prefix/s2_range/RangeSumQuery2D.java) (Medium): O(nm) build, O(1) query

## 3.3 Difference array

- **Signal:** Many range updates, then one materialization. Or a timeline of +1 at start and -1 after end.
- **Invariant:** diff[i] is the change that begins at i. The running sum of diff is the actual array. The -v lands at r + 1, which must be in bounds.
- **Pitfall:** Allocating n instead of n + 1, so a range that ends at n - 1 writes past the end or drops the close. Use long if updates can exceed 2^31.
- **Mutation:** You need the array after every prefix of the update list, online. One difference array no longer answers that; apply updates in order or use a tree.

```java
// updates are [l, r, v], inclusive
long[] diff = new long[n + 1];
for (int[] u : updates) {
    diff[u[0]] += u[2];
    diff[u[1] + 1] -= u[2];
}
long run = 0;
long[] result = new long[n];
for (int i = 0; i < n; i++) {
    run += diff[i];
    result[i] = a[i] + run;
}

// Sparse times (car pooling): do not allocate 1e9 cells.
// Store +passengers at from, -passengers at to, sort the keys, scan.
```

Trace: `n = 5, updates [1,3,+2], [2,4,+3]`

| move | state |
|---|---|
| apply | diff = [0, 2, 3, 0, −2, −3]  (size n + 1) |
| run i=0..4 | 0, 2, 5, 5, 3 |
| result | [0, 2, 5, 5, 3] |

Drills:

- [Range Addition](../../src/main/java/drill/p03_prefix/s3_diff/RangeAddition.java) (Medium): O(n + updates) time
- [Corporate Flight Bookings](../../src/main/java/drill/p03_prefix/s3_diff/CorporateFlightBookings.java) (Medium): O(n + bookings) time
- [Car Pooling](../../src/main/java/drill/p03_prefix/s3_diff/CarPooling.java) (Medium): O(n log n) time
- [Maximum Population Year](../../src/main/java/drill/p03_prefix/s3_diff/MaximumPopulationYear.java) (Easy): O(n + Y) time
