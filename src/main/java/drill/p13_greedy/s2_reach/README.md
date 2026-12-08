# Greedy > Reach, jumps, and gas

> **Signal:** You walk left to right, and the best you can do so far is a single integer (farthest reach, current tank).  
> **Invariant (say this before you code):** If the index you are about to read is beyond the farthest reach, every later index is unreachable too.

## The idea

Walk left to right while keeping one number that summarises everything so far. For Jump Game, it is the **farthest index reachable**; if you ever stand past it, you are stuck. For Jump Game II, it is the end of the current jump's range: when you reach that end, you must jump, and the new range ends at the farthest point seen. For Gas Station, it is the **running tank**: if it goes negative, no start at or before this point works, so restart from the next station.

## When to use it

- Jump game, minimum jumps, gas station, candy (two passes).
- A DP whose state collapses to a single best-so-far number.

## Step by step

1. Jump Game: `reach = 0`; for i: if `i > reach` return false; `reach = max(reach, i + a[i])`.
2. Jump Game II: for i < n - 1: `far = max(far, i + a[i])`; if `i == end`: `jumps++`, `end = far`.
3. Gas Station: `tank += gas[i] - cost[i]`; if `tank < 0`: `start = i + 1`, `tank = 0`. If the total over all stations is negative, return -1.
4. Candy: a left-to-right pass for left neighbours, then a right-to-left pass taking the max.

## Loop condition and pointer moves

- Jump Game II loops to `n - 2`: once you can reach the last index, no more jumps are needed.
- Count a jump only when `i == end`, not at every index.

## Java template

```java
// Can you reach the last index?
int reach = 0;
for (int i = 0; i < a.length; i++) {
    if (i > reach) return false;
    reach = Math.max(reach, i + a[i]);
}
return true;

// Minimum jumps: currentEnd is the end of this jump's range.
// farthest is the best landing inside it. When i == currentEnd, jump++ and extend.
int jumps = 0, end = 0, farthest = 0;
for (int i = 0; i < a.length - 1; i++) {
    farthest = Math.max(farthest, i + a[i]);
    if (i == end) { jumps++; end = farthest; }
}

// Gas station: one start exists iff total gas >= total cost.
// The start is the index after the last time the running tank went negative.
int tank = 0, total = 0, start = 0;
for (int i = 0; i < n; i++) {
    int gain = gas[i] - cost[i];
    tank += gain;
    total += gain;
    if (tank < 0) { start = i + 1; tank = 0; }
}
return total >= 0 ? start : -1;
```

## Worked trace

Input: `Jump II, a = [2, 3, 1, 1, 4]`

| Move | State after the move |
|---|---|
| i=0 | farthest 2 · i == end → jumps 1, end 2 |
| i=1 | farthest 4 |
| i=2 | i == end → jumps 2, end 4 |
| i=3 | loop ends at n − 2 · answer 2 |

## Common mistakes

- Simulating every start for Gas Station (O(n^2)).
- A single pass for Candy, which misses descending runs.
- In Jump Game II, updating the jump count on every index. Jumps increment only when you finish a range, at the boundary you recorded.

## Complexity

O(n) time, O(1) memory (Candy uses O(n)).

## Mutation to practise after the questions

Jumps have a score you want to maximize, not a count you want to minimize (Jump Game VI). The reach integer is not enough. That is a deque.

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [Jump Game](JumpGame.java) | Medium | a[i] is the maximum jump length. Can you reach the last index? One reach integer. | O(n) time |
| 2 | [Jump Game II](JumpGameII.java) | Medium | Minimum number of jumps. Ranges, not a BFS you allocate, though BFS is the same algorithm in disguise. n can be large; do not DP it in O(n^2). | O(n) time |
| 3 | [Gas Station](GasStation.java) | Medium | One circular route. Return the starting station index or -1. The tank-reset argument is the whole proof. Do not simulate a start from every index. | O(n) time |
| 4 | [Candy](Candy.java) | Hard | Each child gets at least 1. A higher rating than a neighbor gets more candies than that neighbor. Two passes: left-to-right for the left neighbor, right-to-left for the right neighbor, take the max. A single pass misses a descending run. | O(n) time |
