# Sliding window > Shrink until valid

> **Signal:** Longest or shortest contiguous segment whose running state (distinct count, sum, coverage) crosses a bound.  
> **Invariant (say this before you code):** After the while loop, [l, r] is valid. l only moves right.

## The idea

Grow the window by moving `r` one step at a time. Whenever the window becomes **invalid** (too many distinct values, a repeated letter, too large a sum), move `l` right until it is valid again. Both pointers only move forward, so each element is added once and removed at most once.

For the **longest** valid window, record the answer after shrinking. For the **shortest** window that satisfies a condition, record it **while** the window still satisfies the condition, inside the shrink loop.

## When to use it

- The longest or shortest contiguous subarray or substring where some count stays within a bound.
- "At most k distinct", "no repeats", "at most k replacements", "covers all characters of t".
- Growing the window can only make it "more invalid", and shrinking can only make it "more valid". This one-way behaviour is what makes the window correct.

## Step by step

1. `l = 0`. For each `r`: add `a[r]` to the state.
2. `while (window [l, r] is invalid)`: remove `a[l]` from the state, then `l++`.
3. Now [l, r] is valid: `best = max(best, r - l + 1)`.
4. (Shortest version: `while (window satisfies the goal)`: record `r - l + 1`, remove `a[l]`, `l++`.)

## Loop condition and pointer moves

- The inner loop is a **while**, not an if: one new element can force several removals.
- l never moves back. If you are tempted to reset l, it is probably not a window problem.
- Removing from a frequency map: decrement, and delete the key when the count reaches 0, so `map.size()` stays the number of distinct values.

## Java template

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

## Worked trace

Input: `at most k = 2 distinct, a = [1, 2, 1, 3, 3]`

| Move | State after the move |
|---|---|
| r=0..2 | {1:2, 2:1} · [0,2] valid · best 3 |
| r=3 add 3 | 3 distinct → drop a[0]: {1:1,2:1,3:1} still 3 |
| …shrink | drop a[1]: {1:1,3:1} · l=2 · valid · len 2 |
| r=4 add 3 | {1:1,3:2} · [2,4] · best stays 3 |

## Common mistakes

- Using `if` instead of `while` for shrinking.
- `map.merge(key, -1, Integer::sum)` when the key is absent inserts -1. Decrement with get/put and remove at 0.
- Applying this to arrays with **negative** numbers when the goal is a sum: the one-way behaviour breaks. Use prefix sums instead.
- Updating a minimum window after you have already shrunk it back to invalid. Update the minimum while it is still valid.

## Complexity

O(n) time (each index enters and leaves once). O(k) or O(alphabet) memory for the state.

## Choose this, not Prefix plus hashmap, when...

- Choose the shrink window when every value is non-negative: growing r only moves the state one way, so l never has to come back.
- Choose the prefix map once a negative value can appear or you must count exact sums: the window loses its monotonic proof.

## Mutation to practise after the questions

Values may be negative and you still want a shortest subarray with sum at least k. The shrink proof dies. Use prefix plus a monotonic deque.

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [Longest Substring Without Repeating](LongestSubstringWithoutRepeating.java) | Medium | At most one of each character. Shrink while the newest char is duplicated. | O(n) time |
| 2 | [Longest Repeating Character Replacement](LongestRepeatingCharacterReplacement.java) | Medium | You may change at most k characters. Window is valid while (length - maxFreq) <= k. maxFreq need not drop exactly; a stale max only makes the window conservative. | O(n) time |
| 3 | [Fruit Into Baskets](FruitIntoBaskets.java) | Medium | Longest subarray with at most 2 distinct values. | O(n) time |
| 4 | [Minimum Window Substring](MinimumWindowSubstring.java) | Hard | Shortest window of s covering all of t, with multiplicities. Update the answer inside the shrink, then return the slice. | O(n) time |
