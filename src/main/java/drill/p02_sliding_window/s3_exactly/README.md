# Sliding window > Exactly k via atMost

> **Signal:** Count subarrays or substrings with exactly k of something (distinct values, odd numbers, sum of 0/1).  
> **Invariant (say this before you code):** exactly(k) = atMost(k) - atMost(k - 1). atMost counts windows, it does not track a max length.

## The idea

Counting windows with **exactly** k distinct values directly is awkward, because shrinking changes the count in both directions. Counting windows with **at most** k is easy with a shrink window: for every right end r, all windows [l..r], [l+1..r], ..., [r..r] are valid, which is `r - l + 1` windows.

Then exactly(k) = atMost(k) - atMost(k - 1).

## When to use it

- "Count subarrays with exactly k distinct values / k odd numbers / sum exactly goal (0/1 array)."
- Any "count with exactly" where the "at most" version is a clean shrink window.

## Step by step

1. Write `atMost(a, k)`: a shrink window, but add `r - l + 1` to a counter for every r.
2. If k < 0, return 0 (there are no windows with at most -1 of anything).
3. Answer = `atMost(a, k) - atMost(a, k - 1)`.

## Loop condition and pointer moves

- Inside atMost: `while (state > k)` shrink, then `count += r - l + 1`.
- Use `long` for the counter; the number of subarrays can be about n^2 / 2.

## Java template

```java
long atMostDistinct(int[] a, int k) {
    if (k < 0) return 0;
    Map<Integer, Integer> freq = new HashMap<>();
    int l = 0;
    long windows = 0;
    for (int r = 0; r < a.length; r++) {
        freq.merge(a[r], 1, Integer::sum);
        while (freq.size() > k) {
            int c = freq.get(a[l]) - 1;
            if (c == 0) freq.remove(a[l]);
            else freq.put(a[l], c);
            l++;
        }
        windows += r - l + 1; // every subarray ending at r that starts in [l, r]
    }
    return windows;
}
// exactly k distinct = atMostDistinct(a, k) - atMostDistinct(a, k - 1);

// Odds: treat each odd number as 1 and each even as 0, then exactly-k sum
// on a 0/1 array is the same subtraction. Positive-only exact sum can also
// be a single shrink that counts how far l can move while sum == k.
```

## Worked trace

Input: `a = [1, 2, 1, 2, 3], k = 2`

| Move | State after the move |
|---|---|
| atMost(2) | adds 1, 2, 3, 4, then shrink to l=3 and add 2 → 12 |
| atMost(1) | every r shrinks to l=r → adds 1 five times → 5 |
| exactly(2) | 12 − 5 = 7 subarrays |

## Common mistakes

- Adding `r - l + 1` in a "longest window" template and calling it a count: those are different questions.
- Forgetting `atMost(-1) = 0`.
- Product less than k (positive numbers) is **not** this pattern: one plain shrink window counts it directly.
- Adding r - l + 1 in the max-length template and calling it a count of exactly-k windows. Those are different accumulators. atMost(-1) must return 0.

## Complexity

O(n) time (two passes). O(k) memory for the frequency map.

## Mutation to practise after the questions

Ask for the longest window with exactly k distinct, not the count. The subtraction no longer applies; shrink while distinct > k and only record when distinct == k.

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [Subarrays with K Different Integers](SubarraysWithKDistinct.java) | Hard | Count subarrays with exactly k distinct integers. Use the subtraction. n can be 1e5. | O(n) time |
| 2 | [Count Number of Nice Subarrays](CountNiceSubarrays.java) | Medium | Count subarrays with exactly k odd numbers. Map the array to 0/1 first. | O(n) time |
| 3 | [Binary Subarrays With Sum](BinarySubarraysWithSum.java) | Medium | 0/1 array. Count subarrays whose sum is exactly goal. | O(n) time |
| 4 | [Subarray Product Less Than K](SubarrayProductLessThanK.java) | Medium | Positive ints. Count subarrays with product < k. A single shrink is enough because the product is monotonic as you move l. This one is not the subtraction form. | O(n) time |
