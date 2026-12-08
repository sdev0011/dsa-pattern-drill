# Dynamic programming > Take or skip

> **Signal:** A sequence of items, each taken at most once or as many times as you want, and the future only cares about a small leftover (capacity, previous house, remaining sum).  
> **Invariant (say this before you code):** dp[c] means the best answer using capacity exactly c, or at most c. Pick one and keep the base case consistent. Downward iteration is what enforces at most once.

## The idea

Dynamic programming = recursion + remembering answers. Define `dp[x]` as the best answer for a smaller version of the problem (the first i houses, or capacity c). Write the **last decision** as a recurrence. For House Robber: either skip house i (`dp[i-1]`) or rob it (`dp[i-2] + a[i]`). Fill the table in an order where everything you read is already computed.

For knapsack-style problems, the direction of the capacity loop decides whether an item can be used once or many times.

## When to use it

- House robber, coin change, partition equal subset sum, 0/1 or unbounded knapsack.
- "Maximum / minimum / count of ways", where choices overlap.

## Step by step

1. Define the state in words: "dp[c] = fewest coins to make amount c".
2. Base case: `dp[0] = 0`; everything else is "impossible" (a big sentinel).
3. Transition: for each item, for each capacity, `dp[c] = best(dp[c], dp[c - w] + gain)`.
4. Answer: `dp[target]` (convert the sentinel to -1 if impossible).

## Loop condition and pointer moves

- **0/1** (each item at most once): loop capacity **downward**, `for (c = cap; c >= w; c--)`, so `dp[c - w]` is still from before this item.
- **Unbounded** (reuse allowed): loop capacity **upward**, `for (c = w; c <= cap; c++)`, so `dp[c - w]` may already include this item.
- House robber needs only two rolling variables.

## Java template

```java
// 0/1 knapsack. dp[c] = best value with capacity exactly consumed, or at most.
int[] dp = new int[cap + 1];
for (Item it : items) {
    for (int c = cap; c >= it.w; c--) {
        dp[c] = Math.max(dp[c], dp[c - it.w] + it.v);
    }
}

// Unbounded min coins. Upward loop. Sentinel for impossible.
int[] coinsDp = new int[amount + 1];
Arrays.fill(coinsDp, amount + 1);
coinsDp[0] = 0;
for (int coin : coins) {
    for (int c = coin; c <= amount; c++) {
        coinsDp[c] = Math.min(coinsDp[c], coinsDp[c - coin] + 1);
    }
}

// House robber: dp[i] = max(dp[i - 1], dp[i - 2] + a[i]). Two rolling ints are enough.
```

## Worked trace

Input: `cap 4, items (w2,v3), (w3,v4)`

| Move | State after the move |
|---|---|
| item 1, c = 4..2 | dp = [0,0,3,3,3] |
| item 2, c = 4..3 | dp[4]=max(3, dp[1]+4)=4, dp[3]=4 → [0,0,3,4,4] |
| contrast | upward loop would give dp[4]=dp[2]+3=6: item 1 used twice |

## Common mistakes

- An upward loop for a 0/1 problem silently allows reuse.
- Using 0 as the "impossible" value in a minimum problem.
- A circular street: run the linear version twice (without the first house, without the last house).
- Looping capacity upward on a 0/1 problem, which silently becomes unbounded. And using 0 as the sentinel for impossible in a min-coins problem where 0 coins is the answer for amount 0; use a large sentinel for the rest.

## Complexity

O(n * capacity) time, O(capacity) memory.

## Choose this, not unbounded knapsack, when...

- 0/1 knapsack: each item at most once → capacity loop runs downward so dp[c − w] is still last round's value.
- Unbounded (coin change): unlimited copies → loop upward so dp[c − w] may already include this item.

## Mutation to practise after the questions

Houses are in a circle. Run the linear robber twice: exclude the last house, exclude the first, take the max. Do not try to add a circular bit to the same array in one pass.

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [House Robber](HouseRobber.java) | Medium | Cannot rob adjacent houses. Max money. Two rolling variables, not an n-array, once the recurrence is clear. | O(n) time, O(1) extra |
| 2 | [House Robber II](HouseRobberII.java) | Medium | Houses form a circle. The first and last cannot both be taken. Two linear runs. Do not write a new circular recurrence. | O(n) time |
| 3 | [Coin Change](CoinChange.java) | Medium | Minimum number of coins to make amount. Unlimited supply. If amount is impossible return -1. Upward loop. | O(amount * coins) time |
| 4 | [Partition Equal Subset Sum](PartitionEqualSubsetSum.java) | Medium | Can the array split into two subsets with the same sum? That is a 0/1 knapsack for capacity sum/2, and only when the total is even. Downward loop. | O(n * sum/2) time |
