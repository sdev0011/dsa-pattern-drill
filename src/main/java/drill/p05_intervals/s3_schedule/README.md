# Intervals > Schedule by earliest end

> **Signal:** Take as many non-overlapping intervals as possible, or delete as few as possible so the rest do not overlap.  
> **Invariant (say this before you code):** Among the intervals that do not conflict with the ones already taken, the one that ends soonest leaves the most room. Sort by end.

## The idea

To fit as many non-overlapping intervals as possible on one resource, sort by **end time** and greedily take every interval that starts after the last one you took ends. The interval that ends earliest leaves the most room for everything after it, so taking it is never worse than any other choice. That swap argument is the proof.

## When to use it

- "Maximum number of non-overlapping intervals" (activity selection).
- "Minimum to remove so the rest don't overlap" = n - (maximum you can keep).
- "Minimum arrows to burst balloons", "longest chain of pairs".

## Step by step

1. Sort by end: `Integer.compare(x[1], y[1])`.
2. `freeAt = Long.MIN_VALUE` (nothing taken yet).
3. For each interval: if `start >= freeAt` (or `>`, see below), take it: `count++`, `freeAt = end`.
4. Return count (or n - count for "minimum removals").

## Loop condition and pointer moves

- `start >= freeAt` when touching is allowed ([1,2] then [2,3]).
- `start > freeAt` when touching conflicts or a strict gap is required (pair chain: b < c).
- Use long for freeAt (or a boolean flag) so that real values of Integer.MIN_VALUE still work.

## Java template

```java
Arrays.sort(intervals, (x, y) -> Integer.compare(x[1], y[1]));
int taken = 0;
int freeAt = Integer.MIN_VALUE;
for (int[] iv : intervals) {
    if (iv[0] >= freeAt) { // >= if touching is allowed
        taken++;
        freeAt = iv[1];
    }
}
// Minimum deletions = n - taken. Same scan.
```

## Worked trace

Input: `by end: [1,4] [3,5] [0,6] [5,7] [8,9]`

| Move | State after the move |
|---|---|
| [1,4] | take · freeAt 4 |
| [3,5], [0,6] | start < 4 → skip both |
| [5,7] | 5 ≥ 4 → take · freeAt 7 |
| [8,9] | take · taken 3, deletions 5 − 3 = 2 |

## Common mistakes

- Sorting by **start**: one long early interval then blocks several short ones.
- Using this when intervals have **weights** (values): then you need DP plus binary search.
- Sorting by start. That fails when a long early interval blocks several short ones.

## Complexity

O(n log n) time, O(1) extra memory.

## Choose this, not Line sweep, when...

- Choose earliest-end scheduling when there is one resource and you want the most intervals it can serve (activity selection).
- Choose the sweep when every interval must be served and you want the fewest resources (maximum depth).

## Mutation to practise after the questions

Each taken interval produces a value, not a count of 1. Earliest-end is no longer optimal. That is weighted interval scheduling: sort by end, binary search the previous compatible, then DP.

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [Non-overlapping Intervals](NonOverlappingIntervals.java) | Medium | Minimum number of intervals to remove so the rest do not overlap. Compute how many you can keep, then subtract from n. | O(n log n) time |
| 2 | [Minimum Number of Arrows](MinimumArrowsToBurstBalloons.java) | Medium | Balloons are closed intervals. An arrow at x bursts every balloon that contains x. Sorting by end and shooting at the end is the same earliest-end scan. Touching balloons share an arrow. | O(n log n) time |
| 3 | [Maximum Length of Pair Chain](MaximumLengthOfPairChain.java) | Medium | Pairs (a, b) with a < b. A chain needs b < next a, a strict gap. Sort by b. This is activity selection with a stricter join. | O(n log n) time |
| 4 | [Activity selection, one packer](ActivitySelectionOnePacker.java) | Medium | Orders occupy [start, end). One packer, no preemption. Maximum number of orders. Sort by end. If the weight of an order mattered, this greedy would be wrong. | O(n log n) time |
