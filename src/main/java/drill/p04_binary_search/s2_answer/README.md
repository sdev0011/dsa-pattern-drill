# Binary search > Search on the answer

> **Signal:** Minimize or maximize a number, and once a value is feasible every value on one side of it is feasible too.  
> **Invariant (say this before you code):** If the problem asks for the minimum feasible value, pred(mid) true shrinks hi to mid. The check itself is a greedy scan, not another binary search.

## The idea

Sometimes nothing is sorted, but the **answer** is a number, and once a value works, every larger value also works (or every smaller one). Example: if ship capacity 15 can ship everything in 5 days, then 16, 17, ... also can. So you binary search the answer itself, and at each guess you run a quick **feasibility check**, usually a greedy scan.

## When to use it

- "Minimize the maximum", "maximize the minimum", "smallest speed / capacity / time such that ...".
- You can write `boolean feasible(x)` in O(n), and it is monotonic.

## Step by step

1. Choose a range: lo = the smallest possible answer, hi = the largest possible answer.
2. `while (lo < hi)`: `mid = lo + (hi - lo) / 2`.
3. **Minimize** (find the first feasible): if `feasible(mid)`, `hi = mid`; else `lo = mid + 1`.
4. **Maximize** (find the last feasible): `mid = lo + (hi - lo + 1) / 2` (round up!); if `feasible(mid)`, `lo = mid`; else `hi = mid - 1`.
5. Return lo.

## Loop condition and pointer moves

- Minimize: round mid **down**, `hi = mid` on success.
- Maximize: round mid **up**, `lo = mid` on success. If you round down here, the loop gets stuck when hi = lo + 1.
- Use long if `hi` can be a sum of many values.

## Java template

```java
// Minimize the smallest feasible capacity. pred is monotonic.
long lo = minPossible, hi = maxPossible; // inclusive
while (lo < hi) {
    long mid = lo + (hi - lo) / 2;
    if (feasible(mid)) hi = mid;
    else lo = mid + 1;
}
return lo;

// Ship packages in order, capacity cap, at most D days:
// walk the array, open a new day when the next weight does not fit.
// feasible iff daysUsed <= D. minPossible = max weight, maxPossible = sum.
```

## Worked trace

Input: `weights [3,2,2,4,1,4], D = 3, lo=4, hi=16`

| Move | State after the move |
|---|---|
| mid=10 | days 2 ≤ 3 → feasible, hi=10 |
| mid=7 | days 3 → feasible, hi=7 |
| mid=5 | days 4 > 3 → lo=6 |
| mid=6 | days 3 → hi=6 · lo == hi → capacity 6 |

## Common mistakes

- Searching array indexes when it is the capacity or speed that is "sorted".
- Choosing a lower bound that is too small (ship capacity must be at least the heaviest package).
- Using it when feasibility is **not** monotonic. Check that before coding.
- Searching the array index when the thing that is sorted is the capacity, the speed, or the max sum. Also using an exclusive range and then returning hi - 1.

## Complexity

O(n log(range)) time, O(1) memory.

## Choose this, not Take or skip, when...

- Choose search-on-answer when feasibility is monotonic in a single number and a greedy check is O(n): O(n log range).
- Choose DP when the choice of where to cut changes future options and no single number orders feasibility; at n = 1e5 the O(n²m) DP will not pass.

## Mutation to practise after the questions

The feasibility check is no longer monotonic. Binary search is invalid; say so before writing code.

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [Koko Eating Bananas](KokoEatingBananas.java) | Medium | Minimize the integer eating speed so the piles are finished within h hours. Hours for a pile are ceil(pile / speed). Speed is what you binary search. | O(n log S) time |
| 2 | [Capacity To Ship Packages](CapacityToShipPackages.java) | Medium | Packages stay in order. Minimize capacity so they ship within D days. The check is a greedy day counter. | O(n log SUM) time |
| 3 | [Split Array Largest Sum](SplitArrayLargestSum.java) | Hard | Split into m contiguous parts. Minimize the largest part sum. Same feasibility shape as shipping. An O(n^2 m) DP exists; reject it when n is 1e5. | O(n log SUM) time |
| 4 | [Aggressive Cows / lockers on a line](AggressiveCows.java) | Hard | Sorted positions. Place k lockers so the minimum gap is maximized. Search the gap. The check places the next locker at the first position that is at least `gap` away. | O(n log DIST) time |
