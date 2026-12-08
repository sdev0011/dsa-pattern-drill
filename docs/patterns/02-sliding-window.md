# 2. Sliding window

**Signal.** A contiguous subarray or substring, and the window only grows on the right and shrinks on the left.

```java
int l = 0;
for (int r = 0; r < n; r++) {
    add(a[r]);
    while (invalid()) remove(a[l++]);
    // longest valid window: update HERE
    // shortest valid window: shrink while valid, update INSIDE that loop
}
```

## 2.1 Fixed length

- **Signal:** The window length is given as k. Nothing is shrunk by a predicate; the left side falls off exactly k steps later.
- **Invariant:** When r >= k - 1, [r - k + 1, r] is the only window under consideration.
- **Pitfall:** Subtracting a[r - k] before the window is full, or updating the answer at r = 0.
- **Mutation:** k is no longer fixed. Switch to the shrink template. Do not keep a deque unless the question asks for the max inside every window.

```java
long sum = 0;
long best = Long.MIN_VALUE;
for (int r = 0; r < a.length; r++) {
    sum += a[r];
    if (r >= k) sum -= a[r - k];
    if (r >= k - 1) best = Math.max(best, sum);
}

// Anagram / permutation of a pattern of length k:
// want[26] from the pattern. A counter named formed is how many letters match exactly.
// Add s[r], drop s[r - k] once r >= k, record r when formed == distinctNeeded.
```

Trace: `a = [1, 12, -5, -6, 50, 3], k = 4`

| move | state |
|---|---|
| r=0..2 | sum 1 → 13 → 8 (window not full, no answer yet) |
| r=3 | sum 2 · window [0,3] · best 2 |
| r=4 | sum 2 + 50 − a[0] = 51 · best 51 |
| r=5 | sum 51 + 3 − a[1] = 42 · best stays 51 |

Drills:

- [Maximum Average Subarray I](../../src/main/java/drill/p02_sliding_window/s1_fixed/MaximumAverageSubarray.java) (Easy): O(n) time
- [Maximum Number of Vowels](../../src/main/java/drill/p02_sliding_window/s1_fixed/MaxVowelsInWindow.java) (Medium): O(n) time
- [Permutation in String](../../src/main/java/drill/p02_sliding_window/s1_fixed/PermutationInString.java) (Medium): O(n) time, O(1) alphabet
- [Find All Anagrams](../../src/main/java/drill/p02_sliding_window/s1_fixed/FindAllAnagrams.java) (Medium): O(n) time

## 2.2 Shrink until valid

- **Signal:** Longest or shortest contiguous segment whose running state (distinct count, sum, coverage) crosses a bound.
- **Invariant:** After the while loop, [l, r] is valid. l only moves right.
- **Pitfall:** Updating a minimum window after you have already shrunk it back to invalid. Update the minimum while it is still valid.
- **Mutation:** Values may be negative and you still want a shortest subarray with sum at least k. The shrink proof dies. Use prefix plus a monotonic deque.

> **Choose this, not the neighbour, when...**  
> Choose the shrink window when every value is non-negative: growing r only moves the state one way, so l never has to come back.  
> Choose the prefix map once a negative value can appear or you must count exact sums: the window loses its monotonic proof.

```java
// Longest window with at most k distinct values.
Map<Integer, Integer> freq = new HashMap<>();
int l = 0, best = 0;
for (int r = 0; r < a.length; r++) {
    freq.merge(a[r], 1, Integer::sum);
    while (freq.size() > k) {
        int c = freq.get(a[l]) - 1;
        if (c == 0) freq.remove(a[l]);
        else freq.put(a[l], c);
        l++;
    }
    best = Math.max(best, r - l + 1);
}

// Shortest window of s that covers every char of t (need counts, not just set).
// formed = number of distinct t-chars currently satisfied.
// while (formed == needDistinct): record length, then drop s[l++].
// Map.merge(key, -1, sum) is wrong when the key is absent: merge inserts -1.
// Decrement with get, then remove on zero.
```

Trace: `at most k = 2 distinct, a = [1, 2, 1, 3, 3]`

| move | state |
|---|---|
| r=0..2 | {1:2, 2:1} · [0,2] valid · best 3 |
| r=3 add 3 | 3 distinct → drop a[0]: {1:1,2:1,3:1} still 3 |
| …shrink | drop a[1]: {1:1,3:1} · l=2 · valid · len 2 |
| r=4 add 3 | {1:1,3:2} · [2,4] · best stays 3 |

Drills:

- [Longest Substring Without Repeating](../../src/main/java/drill/p02_sliding_window/s2_shrink/LongestSubstringWithoutRepeating.java) (Medium): O(n) time
- [Longest Repeating Character Replacement](../../src/main/java/drill/p02_sliding_window/s2_shrink/LongestRepeatingCharacterReplacement.java) (Medium): O(n) time
- [Fruit Into Baskets](../../src/main/java/drill/p02_sliding_window/s2_shrink/FruitIntoBaskets.java) (Medium): O(n) time
- [Minimum Window Substring](../../src/main/java/drill/p02_sliding_window/s2_shrink/MinimumWindowSubstring.java) (Hard): O(n) time

## 2.3 Exactly k via atMost

- **Signal:** Count subarrays or substrings with exactly k of something (distinct values, odd numbers, sum of 0/1).
- **Invariant:** exactly(k) = atMost(k) - atMost(k - 1). atMost counts windows, it does not track a max length.
- **Pitfall:** Adding r - l + 1 in the max-length template and calling it a count of exactly-k windows. Those are different accumulators. atMost(-1) must return 0.
- **Mutation:** Ask for the longest window with exactly k distinct, not the count. The subtraction no longer applies; shrink while distinct > k and only record when distinct == k.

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

Trace: `a = [1, 2, 1, 2, 3], k = 2`

| move | state |
|---|---|
| atMost(2) | adds 1, 2, 3, 4, then shrink to l=3 and add 2 → 12 |
| atMost(1) | every r shrinks to l=r → adds 1 five times → 5 |
| exactly(2) | 12 − 5 = 7 subarrays |

Drills:

- [Subarrays with K Different Integers](../../src/main/java/drill/p02_sliding_window/s3_exactly/SubarraysWithKDistinct.java) (Hard): O(n) time
- [Count Number of Nice Subarrays](../../src/main/java/drill/p02_sliding_window/s3_exactly/CountNiceSubarrays.java) (Medium): O(n) time
- [Binary Subarrays With Sum](../../src/main/java/drill/p02_sliding_window/s3_exactly/BinarySubarraysWithSum.java) (Medium): O(n) time
- [Subarray Product Less Than K](../../src/main/java/drill/p02_sliding_window/s3_exactly/SubarrayProductLessThanK.java) (Medium): O(n) time
