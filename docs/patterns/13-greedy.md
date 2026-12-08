# 13. Greedy

**Signal.** A sort key plus one scan is optimal, and you can say what exchange would not improve the answer.

```java
// 1. Name the sort key.
// 2. State the invariant the scan preserves.
// 3. If you cannot say why a swap would not help, it is not greedy yet.
//    It is probably DP or binary search on the answer.
```

## 13.1 Sort, then one scan

- **Signal:** Assign, group, or reconstruct by a key that is obvious once the counterexample to the wrong key is in front of you.
- **Invariant:** After each take, the remaining problem is the same shape, and the take did not block a better later take.
- **Pitfall:** Sorting by the wrong end (start instead of deadline, height instead of the number of people in front). Write the key in words before calling sort.
- **Mutation:** Items have two competing keys that do not share an order (weight and value with a capacity). Greedy by ratio fails. That is knapsack DP.

```java
// Cookies: smallest greed gets the smallest cookie that works.
Arrays.sort(g); Arrays.sort(s);
int i = 0;
for (int cookie : s) {
    if (i < g.length && cookie >= g[i]) i++;
}
return i;

// Task scheduler: max frequency f, the frame is (f - 1) * (n + 1) + (how many tasks share frequency f).
// Answer is max(tasks.length, that frame). A heap simulation is the same greedy, slower.
// Queue reconstruction: sort by height desc, then by k asc. Insert each person at index k
// in a list. Taller people are already placed, so index k counts them.
```

Trace: `greed g = [1,2,3], cookies s = [1,1]`

| move | state |
|---|---|
| cookie 1 | ≥ g[0]=1 → child 0 content · i=1 |
| cookie 1 | < g[1]=2 → wasted · answer 1 |

Drills:

- [Assign Cookies](../../src/main/java/drill/p13_greedy/s1_sortscan/AssignCookies.java) (Easy): O(n log n) time
- [Queue Reconstruction by Height](../../src/main/java/drill/p13_greedy/s1_sortscan/QueueReconstructionByHeight.java) (Medium): O(n^2) for list insert, or O(n log n) with a tree
- [Hand of Straights](../../src/main/java/drill/p13_greedy/s1_sortscan/HandOfStraights.java) (Medium): O(n log n) time
- [Task Scheduler](../../src/main/java/drill/p13_greedy/s1_sortscan/TaskScheduler.java) (Medium): O(n) time after counting

## 13.2 Reach, jumps, and gas

- **Signal:** You walk left to right, and the best you can do so far is a single integer (farthest reach, current tank).
- **Invariant:** If the index you are about to read is beyond the farthest reach, every later index is unreachable too.
- **Pitfall:** In Jump Game II, updating the jump count on every index. Jumps increment only when you finish a range, at the boundary you recorded.
- **Mutation:** Jumps have a score you want to maximize, not a count you want to minimize (Jump Game VI). The reach integer is not enough. That is a deque.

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

Trace: `Jump II, a = [2, 3, 1, 1, 4]`

| move | state |
|---|---|
| i=0 | farthest 2 · i == end → jumps 1, end 2 |
| i=1 | farthest 4 |
| i=2 | i == end → jumps 2, end 4 |
| i=3 | loop ends at n − 2 · answer 2 |

Drills:

- [Jump Game](../../src/main/java/drill/p13_greedy/s2_reach/JumpGame.java) (Medium): O(n) time
- [Jump Game II](../../src/main/java/drill/p13_greedy/s2_reach/JumpGameII.java) (Medium): O(n) time
- [Gas Station](../../src/main/java/drill/p13_greedy/s2_reach/GasStation.java) (Medium): O(n) time
- [Candy](../../src/main/java/drill/p13_greedy/s2_reach/Candy.java) (Hard): O(n) time

## 13.3 Exchange argument

- **Signal:** Processing items in a specific order dominates every other order. The proof is a swap of two adjacent out-of-order items.
- **Invariant:** If two adjacent items are in the wrong order, swapping them never makes the answer worse. After the sort, a single scan enforces the local rule.
- **Pitfall:** Citing greedy without the swap. In an interview the swap sentence is the answer; the code is short.
- **Mutation:** The objective is the ratio of two sums you both control (hire k workers). A single sort no longer closes it. That went to two heaps.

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

Trace: `p = [7, 1, 5, 3, 6, 4]`

| move | state |
|---|---|
| 1 → 5 | +4 |
| 3 → 6 | +3 |
| falls | skipped · profit 7 |

Drills:

- [Best Time to Buy and Sell Stock II](../../src/main/java/drill/p13_greedy/s3_exchange/BestTimeToBuyAndSellStockII.java) (Easy): O(n) time
- [Partition Labels](../../src/main/java/drill/p13_greedy/s3_exchange/PartitionLabels.java) (Medium): O(n) time
- [Car Fleet](../../src/main/java/drill/p13_greedy/s3_exchange/CarFleet.java) (Medium): O(n log n) time
- [Maximum Units on a Truck](../../src/main/java/drill/p13_greedy/s3_exchange/MaximumUnitsOnTruck.java) (Easy): O(n log n) time
