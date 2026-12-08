# Greedy > Exchange argument

> **Signal:** Processing items in a specific order dominates every other order. The proof is a swap of two adjacent out-of-order items.  
> **Invariant (say this before you code):** If two adjacent items are in the wrong order, swapping them never makes the answer worse. After the sort, a single scan enforces the local rule.

## The idea

An exchange argument proves greedy correct: take any optimal answer, find two adjacent choices that disagree with your greedy order, and show that swapping them does not make the answer worse. Repeat until the optimal answer matches greedy. In interviews, saying this swap sentence out loud is the proof.

## When to use it

- Best Time to Buy and Sell Stock II (take every rise), partition labels, car fleet, maximum units on a truck.
- Problems where some ordering clearly dominates all the others.

## Step by step

1. Name the order (highest units per box first; cars closest to the target first).
2. State the swap: "exchanging a poorer box for a richer one never lowers the total".
3. Sort or scan in that order and apply the local rule.

## Loop condition and pointer moves

- Stock II: add `p[i] - p[i - 1]` whenever it is positive.
- Partition labels: extend the current part's end to the last index of every letter inside it; cut when `i == end`.
- Car fleet: sort by position descending; a car whose arrival time is at most the fleet ahead's time joins that fleet.

## Java template

```java
// Stock II: take every increase. A rising day is always worth taking.
// That is the exchange: skipping a rise cannot help, and a fall is never taken.
int profit = 0;
for (int i = 1; i < p.length; i++) {
    if (p[i] > p[i - 1]) profit += p[i] - p[i - 1];
}

// Car fleet: sort by position descending (closest to destination first).
// A car joins the fleet in front of it when its arrival time is <= that fleet's time.
// Else it opens a new fleet. Arrival = (target - pos) / speed, in double.

// Partition labels: last index of each char.
// Walk, extend the end of the current part to the last index of every char inside it.
// When i == end, cut a part.
```

## Worked trace

Input: `p = [7, 1, 5, 3, 6, 4]`

| Move | State after the move |
|---|---|
| 1 → 5 | +4 |
| 3 → 6 | +3 |
| falls | skipped · profit 7 |

## Common mistakes

- Using the Stock II greedy when there is a cooldown or a fee: then it is DP.
- Comparing arrival times with integer division; use double.
- Citing greedy without the swap. In an interview the swap sentence is the answer; the code is short.

## Complexity

O(n) or O(n log n) with a sort.

## Mutation to practise after the questions

The objective is the ratio of two sums you both control (hire k workers). A single sort no longer closes it. That went to two heaps.

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [Best Time to Buy and Sell Stock II](BestTimeToBuyAndSellStockII.java) | Easy | As many transactions as you want, hold at most one share. Sum every upward step. If a cooldown or a fee appears, this greedy is over; that is DP. | O(n) time |
| 2 | [Partition Labels](PartitionLabels.java) | Medium | Cut the string into as many parts as possible so each letter lives in at most one part. The last-index extension is the whole algorithm. | O(n) time |
| 3 | [Car Fleet](CarFleet.java) | Medium | Cars going to the same target cannot pass. A faster car that would arrive earlier joins the slower car in front. Sort by position. Count fleets. | O(n log n) time |
| 4 | [Maximum Units on a Truck](MaximumUnitsOnTruck.java) | Easy | Boxes have a count and units per box. The truck holds a limited number of boxes. Take the highest units per box first. Say the swap: exchanging a poorer box for a richer one never hurts. | O(n log n) time |
