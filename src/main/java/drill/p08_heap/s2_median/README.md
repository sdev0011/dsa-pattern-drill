# Heaps > Two heaps

> **Signal:** A running median, or two ordered sets that must stay balanced (affordable projects versus best profit).  
> **Invariant (say this before you code):** lo is a max-heap of the smaller half, hi is a min-heap of the larger half. Sizes differ by at most one. Every value in lo is <= every value in hi.

## The idea

Split the numbers into two halves: `lo` is a **max**-heap holding the smaller half, and `hi` is a **min**-heap holding the larger half. Keep their sizes equal or let lo have one extra. Then the median is `lo.peek()` (odd count) or the average of `lo.peek()` and `hi.peek()` (even count).

The same two-heap idea also covers "affordable projects vs best profit" (IPO) and "keep the k smallest qualities" (hire workers).

## When to use it

- Running median of a stream, or the median of every sliding window.
- Two groups that you move items between in sorted order.

## Step by step

1. Add x: if lo is empty or `x <= lo.peek()`, offer to lo; else offer to hi.
2. Rebalance: if `lo.size() > hi.size() + 1`, move lo's top to hi; if `hi.size() > lo.size()`, move hi's top to lo.
3. Median: `lo.size() > hi.size()` ? `lo.peek()` : `(lo.peek() + (double) hi.peek()) / 2`.

## Loop condition and pointer moves

- Rebalance after every insert, and only after the value is in a heap.
- Sliding window: you must also **delete** the value that leaves. Either use lazy deletion (a map of pending removals) or a TreeSet ordered by (value, index).

## Java template

```java
PriorityQueue<Integer> lo = new PriorityQueue<>(Collections.reverseOrder());
PriorityQueue<Integer> hi = new PriorityQueue<>();
void add(int x) {
    if (lo.isEmpty() || x <= lo.peek()) lo.offer(x);
    else hi.offer(x);
    if (lo.size() > hi.size() + 1) hi.offer(lo.poll());
    else if (hi.size() > lo.size()) lo.offer(hi.poll());
}
double median() {
    if (lo.size() > hi.size()) return lo.peek();
    return (lo.peek() + (double) hi.peek()) / 2.0;
}

// IPO shape, not a median: min-heap of projects by capital required.
// Move every project you can now afford into a max-heap of profits. Take the best.
// That is still two heaps, with a different invariant. Say the invariant before coding.
```

## Worked trace

Input: `add 5, 2, 8`

| Move | State after the move |
|---|---|
| add 5 | lo [5] · hi [] · median 5 |
| add 2 | lo [5,2] too big → move 5 → lo [2], hi [5] · median 3.5 |
| add 8 | hi [5,8] bigger → move 5 → lo [5,2], hi [8] · median 5 |

## Common mistakes

- `(lo.peek() + hi.peek()) / 2` in int: it overflows and also truncates. Convert to double first.
- Letting the sizes drift apart by more than one.
- Rebalancing before the new value is in a heap, or averaging two ints in int arithmetic so the median truncates. Cast one side to double.

## Complexity

O(log n) per insert, O(1) per median. Sliding window: O(n log k).

## Mutation to practise after the questions

The window slides and you must delete an arbitrary value, not the top. Lazy-delete: a map of pending removals, and pop a top only when it is pending.

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [Find Median from Data Stream](FindMedianFromDataStream.java) | Hard | addNum and findMedian. The two-heap invariant above. Do not sort on each query. | O(log n) add, O(1) median |
| 2 | [Sliding Window Median](SlidingWindowMedian.java) | Hard | Median of every window of size k. You must delete the element that falls out. Lazy deletion on both heaps, and keep the size counters honest after skips. | O(n log k) time |
| 3 | [IPO](IPO.java) | Hard | k distinct projects. You gain profit as capital. At each step you may only start a project whose capital requirement you already meet. Maximize final capital. | O(n log n) time |
| 4 | [Minimum Cost to Hire K Workers](MinimumCostToHireKWorkers.java) | Hard | Pay is proportional to quality, and you pay at least wage[i]. Hire exactly k. Sort by wage/quality ratio. A heap keeps the k smallest qualities in the window of workers you are allowed to underpay at the current ratio. | O(n log n) time |
