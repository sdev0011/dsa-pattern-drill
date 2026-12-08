# Monotonic stack and deque > Histogram rectangle

> **Signal:** Largest rectangle inside a histogram, or inside a binary matrix by treating each row as a histogram.  
> **Invariant (say this before you code):** A sentinel 0 at the end flushes the stack. When you pop a bar, it is the shortest bar of a rectangle that extends from the new stack top to the current index, exclusive.

## The idea

Keep a stack of bar indexes with increasing heights. When a shorter bar arrives, every taller bar on the stack can no longer extend to the right. Pop it: it is the **shortest** bar of a rectangle that stretches from the index under it on the stack (exclusive) to the current index (exclusive). Compute that area. A sentinel bar of height 0 at the end flushes everything left on the stack.

## When to use it

- Largest rectangle in a histogram.
- Largest rectangle of 1s in a matrix: treat each row as a histogram of column heights.
- Trapping rain water with a stack; sum of subarray ranges.

## Step by step

1. Loop `i` from 0 to n (inclusive). Let `h = (i == n) ? 0 : heights[i]`.
2. `while (!st.isEmpty() && heights[st.peek()] > h)`: `height = heights[st.pop()]`; `width = st.isEmpty() ? i : i - st.peek() - 1`; update best with `height * width`.
3. `st.push(i)`.

## Loop condition and pointer moves

- Pop with **strict** `>` and use the sentinel 0: equal bars are handled correctly.
- Width is from the new stack top + 1 to i - 1, which is `i - st.peek() - 1`; if the stack is empty, the bar extends to index 0, so the width is `i`.

## Java template

```java
int n = h.length;
int[] a = Arrays.copyOf(h, n + 1); // a[n] == 0 flushes the stack
Deque<Integer> st = new ArrayDeque<>();
int best = 0;
for (int i = 0; i <= n; i++) {
    while (!st.isEmpty() && a[st.peek()] > a[i]) {
        int height = a[st.pop()];
        int width = st.isEmpty() ? i : i - st.peek() - 1;
        best = Math.max(best, height * width);
    }
    st.push(i);
}
// Binary matrix: for each row, height[c] = 0 if the cell is 0,
// else height[c] + 1 from the previous row. Run the histogram on each row.
```

## Worked trace

Input: `h = [2, 1, 2] + sentinel 0`

| Move | State after the move |
|---|---|
| i=1 (1) | pop bar 2 · width 1 · area 2 |
| i=2 (2) | push · stack [1,2] |
| i=3 (0) | pop bar 2 · width 3−1−1 = 1 · area 2 |
| … | pop bar 1 · stack empty, width 3 · area 3 · best 3 |

## Common mistakes

- Appending the sentinel to the caller's array (it changes the input).
- Getting the width wrong when the stack becomes empty.
- Popping with >= on both directions and splitting equal bars so the full width is never seen. The sentinel form with a strict > pop computes the max area once, correctly, including duplicates.

## Complexity

O(n) time, O(n) memory.

## Mutation to practise after the questions

The histogram is circular. A sentinel at the end is the wrong close. Run the linear algorithm on a conceptual 2n copy and only accept rectangles that do not wrap past n, or the area will use the same bar twice.

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [Largest Rectangle in Histogram](LargestRectangleInHistogram.java) | Hard | Heights of adjacent bars. Largest rectangle that fits under them. Use the sentinel form. Do not mutate the caller's array if a later part still needs it. | O(n) time |
| 2 | [Maximal Rectangle](MaximalRectangle.java) | Hard | Binary matrix. Largest rectangle of 1s. Build a histogram per row and reuse the previous answer. If you restart heights from scratch each row you will still pass, slowly. | O(rows * cols) time |
| 3 | [Sum of Subarray Ranges](SumOfSubarrayRanges.java) | Medium | For every subarray add (max - min). That is sum of subarray maxes minus sum of subarray mins. Two monotonic passes, opposite comparisons. | O(n) time |
| 4 | [Trapping Rain Water, stack pass](TrappingRainWaterStack.java) | Hard | You already did this with two pointers. Do it again with a monotonic stack of decreasing bars, as a second technique, and confirm both answers match on a case with an interior valley. | O(n) time |
