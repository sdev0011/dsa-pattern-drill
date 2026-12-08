# Sliding window > Fixed length

> **Signal:** The window length is given as k. Nothing is shrunk by a predicate; the left side falls off exactly k steps later.  
> **Invariant (say this before you code):** When r >= k - 1, [r - k + 1, r] is the only window under consideration.

## The idea

The window always holds exactly k elements. Moving it one step to the right means **adding** the new element on the right and **removing** the element that falls off on the left (the one k positions back). You update a running state (a sum, or letter counts) in O(1) instead of recomputing the whole window.

## When to use it

- "Every subarray / substring of length k."
- Maximum average or sum of size k, anagram of a pattern of length k.

## Step by step

1. For `r` from 0 to n - 1: add `a[r]` to the state.
2. If `r >= k`, remove `a[r - k]` (it just left the window).
3. If `r >= k - 1`, the window [r - k + 1, r] is full: update the answer.

## Loop condition and pointer moves

- Add first, then remove `a[r - k]` only once `r >= k`; before that nothing has fallen off.
- Read the answer only once `r >= k - 1`. Reading earlier would use a window shorter than k.
- There is no `while` loop: the left side moves exactly one step each time.

## Java template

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

## Worked trace

Input: `a = [1, 12, -5, -6, 50, 3], k = 4`

| Move | State after the move |
|---|---|
| r=0..2 | sum 1 → 13 → 8 (window not full, no answer yet) |
| r=3 | sum 2 · window [0,3] · best 2 |
| r=4 | sum 2 + 50 − a[0] = 51 · best 51 |
| r=5 | sum 51 + 3 − a[1] = 42 · best stays 51 |

## Common mistakes

- Subtracting `a[r - k]` before the window is full (negative index).
- Updating the answer at `r = 0` with a partial window.
- Recomputing the whole window each step, which is O(n * k).
- Subtracting a[r - k] before the window is full, or updating the answer at r = 0.

## Complexity

O(n) time. O(1) memory, or O(alphabet) for letter counts.

## Mutation to practise after the questions

k is no longer fixed. Switch to the shrink template. Do not keep a deque unless the question asks for the max inside every window.

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [Maximum Average Subarray I](MaximumAverageSubarray.java) | Easy | Fixed window k. Maximum average is maximum sum; do not recompute the average from scratch. | O(n) time |
| 2 | [Maximum Number of Vowels](MaxVowelsInWindow.java) | Medium | Fixed window of length k. Maximum vowels inside any window. The left side falls off exactly k steps later; there is no validity predicate. | O(n) time |
| 3 | [Permutation in String](PermutationInString.java) | Medium | Does any window of s2 of length s1.length() have the same character counts as s1? | O(n) time, O(1) alphabet |
| 4 | [Find All Anagrams](FindAllAnagrams.java) | Medium | Return every start index in s where the window of length p.length() is an anagram of p. | O(n) time |
