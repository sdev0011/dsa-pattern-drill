# Two pointers > Opposite ends

> **Signal:** A sorted array, or a range where the answer is some (l, r) and moving one end only gets worse.  
> **Invariant (say this before you code):** Every index outside [l, r] has already been rejected. The next move shrinks that interval.

## The idea

Put one pointer at the first element (`l = 0`) and one at the last (`r = n - 1`). At each step, look at the pair (l, r) and decide which side **cannot be part of any better answer**. Throw that side away by moving its pointer inward. The window [l, r] shrinks by at least one each step, so the loop ends after at most n steps.

The whole trick is the proof that the side you drop is useless. In a sorted array, if `a[l] + a[r]` is too small, every pair that uses `a[l]` with anything at or left of r is also too small, because a[r] is already the largest value still available. So `l` can never help again: `l++`.

## When to use it

- The array is **sorted**, or you can sort it without breaking the question.
- The answer is a **pair** of positions, or depends on both ends (palindrome, container, trapping water).
- The task asks for O(1) extra memory, so a HashMap is not allowed.

## Step by step

1. `l = 0`, `r = n - 1`.
2. While `l < r`, look at the pair (l, r).
3. If it is the answer, record it, and either return or move **both** pointers inward (to look for more answers).
4. If the value is too small, move the pointer that makes it bigger (in a sorted array, `l++`).
5. If the value is too big, move the pointer that makes it smaller (`r--`).
6. When the loop ends, every pair has been ruled out.

## Loop condition and pointer moves

- **`while (l < r)`**: use this when l and r must be **two different elements** (a pair sum, a container). When l == r, only one element is left, so no pair remains.
- **`while (l <= r)`**: use this when a single middle element still needs checking (for example, processing every element from both ends, or a binary-search-style loop). For pairs it is almost always wrong, because it lets you pair an element with itself.
- **Move left (`l++`)** when you need a **larger** value (sorted ascending) or when the left side is the "weaker" one (the shorter wall in Container With Most Water).
- **Move right (`r--`)** when you need a **smaller** value, or the right side is the weaker one.
- **Move both (`l++; r--`)** after you record a match and want to keep searching, and in palindrome checks where both ends matched.

## Java template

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

## Worked trace

Input: `a = [1, 3, 4, 6, 8], target = 10`

| Move | State after the move |
|---|---|
| l=0, r=4 | 1 + 8 = 9 < 10 → l++  (index 0 rejected forever) |
| l=1, r=4 | 3 + 8 = 11 > 10 → r--  (index 4 rejected) |
| l=1, r=3 | 3 + 6 = 9 < 10 → l++ |
| l=2, r=3 | 4 + 6 = 10 → return [2, 3] |

## Common mistakes

- Moving the wrong pointer. Write the reason in a comment before coding: "sum too small, so l is useless".
- Using `<=` for a pair problem, which pairs an element with itself.
- Overflow: `a[l] + a[r]` can exceed int. Cast to `long`.
- Using it on **unsorted** input. The "throw a side away" proof only works when the order tells you something.
- Moving both pointers when only one side breaks the condition. For water, advance the shorter side only.

## Complexity

O(n) time, because each step moves a pointer and there are n positions. O(1) extra memory.

## Mutation to practise after the questions

Drop the sorted guarantee. The opposite-ends template is no longer valid; say which pattern replaces it.

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [Two Sum II](TwoSumII.java) | Easy | Sorted ints. Return the 1-based index pair that sums to target. Constant extra memory. | O(n) time, O(1) extra |
| 2 | [Valid Palindrome](ValidPalindrome.java) | Easy | Ignore non-alphanumeric characters and case. Advance the end that fails the predicate. | O(n) time, O(1) extra |
| 3 | [Container With Most Water](ContainerWithMostWater.java) | Medium | Heights on a line. Maximize min(h[l], h[r]) * (r - l). Advance the shorter side and say why the other side cannot be discarded. | O(n) time, O(1) extra |
| 4 | [Trapping Rain Water](TrappingRainWater.java) | Hard | Advance the side whose running max is smaller. Water at the pointer is that max minus height. Do not use a stack for this pass. | O(n) time, O(1) extra |
