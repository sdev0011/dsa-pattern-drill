# Bits > Bitmasks

> **Signal:** n <= 20, or you need every subset, or a state is a set of visited nodes or used letters.  
> **Invariant (say this before you code):** The mask is the set. Bit i set means element i is in. Submasks of a mask m are enumerated by x = (x - 1) & m, starting from x = m, and stopping after x = 0.

## The idea

If there are at most about 20 items, a set of items fits in an int: bit i is 1 when item i is in the set. Iterating `mask` from 0 to `2^n - 1` visits every subset. A mask can also be **state** in BFS or DP: "the set of nodes visited so far" or "the numbers already picked". Then `(node, mask)` or `mask` is the memo key.

## When to use it

- All subsets without recursion, word letter signatures (26 bits), games with "each number once", shortest path that visits every node (n <= 12).
- n is small (<= 20) and the brute force over orders is too slow.

## Step by step

1. Test bit i: `(mask & (1 << i)) != 0`. Set it: `mask | (1 << i)`. Clear it: `mask & ~(1 << i)`.
2. Subsets: `for (mask = 0; mask < (1 << n); mask++)`.
3. Visit-all BFS: start a queue with `(i, 1 << i)` for every i; the goal is `mask == (1 << n) - 1`.
4. Game memo: `memo[mask]` = can the player to move win from this state?

## Loop condition and pointer moves

- 2^20 is about a million: fine. 2^40 is not; say so and look for another idea (meet in the middle).
- Shift with `1L` when you need bit 31 or above.

## Java template

```java
// All subset sums, n <= 20.
int n = a.length;
int N = 1 << n;
int[] sum = new int[N];
for (int mask = 0; mask < N; mask++) {
    for (int i = 0; i < n; i++) {
        if ((mask & (1 << i)) != 0) sum[mask] += a[i];
    }
}
// Faster subset sums: for mask in 1..N-1, take lowbit, sum[mask] = sum[mask ^ low] + a[bit].

// Word signatures: sig |= 1 << (c - 'a'). Two words share a letter iff (sig[i] & sig[j]) != 0.

// Visit every node, n <= 20, unweighted: BFS on (node, mask).
// Encode state as node * (1 << n) + mask. Start from every node with its own bit set
// if the start is free, or from node 0 if the prompt fixes the start.
```

## Worked trace

Input: `a = [2, 3, 5]`

| Move | State after the move |
|---|---|
| mask 001..011 | sums 2, 3, 5 |
| mask 100..111 | sums 5, 7, 8, 10 |
| note | mask 011 = {2,3}, mask 101 = {2,5} |

## Common mistakes

- `1 << n` with n >= 31 overflows int.
- Marking only the node as visited in BFS, instead of the (node, mask) pair.
- 1 << n in a 32-bit int when n >= 31. Use 1L << n only if you truly need bit 31 or higher, and do not shift a 1 into the sign bit and then use it as an array length.

## Complexity

O(2^n * n) typically.

## Mutation to practise after the questions

n is 40. A mask of visited items is impossible. Say the bound and look for a different state (meet in the middle splits 40 into two 20s).

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [Subsets, bitmask build](SubsetsBitmask.java) | Medium | Build all subsets by iterating masks, as a second implementation next to the recursive one. The order will differ. The set of answers will not. | O(n * 2^n) time |
| 2 | [Maximum Product of Word Lengths](MaximumProductOfWordLengths.java) | Medium | Two words share no letter. Maximize the product of their lengths. A 26-bit signature per word, then a double loop of AND == 0. | O(n^2 + total chars) time |
| 3 | [Can I Win](CanIWin.java) | Medium | Integers 1..maxChoosableInteger, used at most once. Two players add to a running total. Can the first player force a total >= desired? Memo on the mask of used numbers. If the sum of the pool is already < desired, return false immediately. | O(2^n * n) time |
| 4 | [Shortest Path Visiting All Nodes](ShortestPathVisitingAllNodes.java) | Hard | Undirected connected graph, n <= 12. Shortest path that visits every node, revisits allowed. BFS on (node, visited mask), not a permutation search. The mask is only the visited set. | O(n^2 * 2^n) time |
