# Prefix and difference > Prefix plus hashmap

> **Signal:** Count or find a subarray whose sum (or sum mod k, or balance of 0 and 1) equals a target. Values may be negative.  
> **Invariant (say this before you code):** The map stores prefixes strictly before the current index. The empty prefix 0 is inserted before the loop.

## The idea

Let `prefix[i]` be the sum of the first i elements. The sum of a subarray (j, i] is `prefix[i] - prefix[j]`. So "subarray sum == k" becomes "find an earlier prefix equal to `prefix - k`". Walk left to right, keep a HashMap from prefix value to how many times you have seen it, and look up `prefix - k` at each step.

This works with negative numbers, which is exactly where a sliding window fails.

## When to use it

- Count or find subarrays with sum k, sum divisible by k, or "equal number of 0s and 1s" (map 0 to -1, then look for sum 0).
- Values can be negative.

## Step by step

1. `map.put(0, 1)`: the empty prefix, so subarrays that start at index 0 are counted.
2. For each x: `prefix += x`.
3. **First** query: `count += map.getOrDefault(prefix - k, 0)`.
4. **Then** insert: `map.merge(prefix, 1, Integer::sum)`.
5. For "longest" questions, store the **first index** of each prefix instead of a count, and never overwrite it.

## Loop condition and pointer moves

- Query before insert, so a subarray never matches itself (length 0).
- For mod k in Java, `%` can be negative: use `((prefix % k) + k) % k`.

## Java template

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

## Worked trace

Input: `a = [1, 2, -1, 1], target = 2, seen = {0:1}`

| Move | State after the move |
|---|---|
| x=1, p=1 | query p−2 = −1 → 0 · insert 1 |
| x=2, p=3 | query 1 → 1 (that is [2]) · count 1 · insert 3 |
| x=−1, p=2 | query 0 → 1 (that is [1,2,−1]) · count 2 · insert 2 |
| x=1, p=3 | query 1 → 1 (that is [2,−1,1]) · count 3 |

## Common mistakes

- Forgetting to seed the map with `0 -> 1` (or `0 -> -1` for the index version).
- Inserting before querying.
- Using int for the prefix when sums can overflow. Use long.
- Inserting the current prefix before the query, which makes a subarray see itself. For mod k, Java's % is negative; normalize with (x % k + k) % k.

## Complexity

O(n) time, O(n) memory.

## Choose this, not Shrink until valid, when...

- Choose the prefix map when values can be negative, or the question counts subarrays with an exact sum, remainder, or balance.
- Choose the shrink window when values are positive and you want a longest or shortest segment: it is O(1) memory.

## Mutation to practise after the questions

All values are positive and you want the shortest subarray with sum >= k. Drop the map; use a shrink window.

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [Subarray Sum Equals K](SubarraySumEqualsK.java) | Medium | Values may be negative. Count subarrays that sum to k. | O(n) time, O(n) memory |
| 2 | [Continuous Subarray Sum](ContinuousSubarraySum.java) | Medium | Is there a subarray of length at least 2 whose sum is a multiple of k? Store the first index of each residue. | O(n) time |
| 3 | [Contiguous Array](ContiguousArray.java) | Medium | 0/1 array. Longest subarray with an equal number of 0s and 1s. Map one of the values to -1. | O(n) time |
| 4 | [Subarray Sums Divisible by K](SubarraySumsDivisibleByK.java) | Medium | Count subarrays whose sum is divisible by k. Normalize a negative remainder before using it as a key. | O(n) time |
