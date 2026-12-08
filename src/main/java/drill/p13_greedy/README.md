# 13. Greedy

**When you see this:** A sort key plus one scan is optimal, and you can say what exchange would not improve the answer.

## The shared shape

```java
// 1. Name the sort key.
// 2. State the invariant the scan preserves.
// 3. If you cannot say why a swap would not help, it is not greedy yet.
//    It is probably DP or binary search on the answer.
```

## Which subpattern?

**Sort then one scan** when a sort key makes the best choice obvious at each step. **Reach / jumps / gas** when you walk left to right keeping one running number (farthest reach, tank). **Exchange argument** when the proof is "swapping two adjacent items in the wrong order never helps". If you cannot say why greedy is safe, it is probably DP.

| Subpattern | Reach for it when |
|---|---|
| [Sort, then one scan](s1_sortscan/README.md) | Assign, group, or reconstruct by a key that is obvious once the counterexample to the wrong key is in front of you. |
| [Reach, jumps, and gas](s2_reach/README.md) | You walk left to right, and the best you can do so far is a single integer (farthest reach, current tank). |
| [Exchange argument](s3_exchange/README.md) | Processing items in a specific order dominates every other order. The proof is a swap of two adjacent out-of-order items. |

## Recognition check

> You can jump forward at most a[i] steps from index i. Can you reach the last index, in linear time?

<details><summary>Answer</summary>

One farthest-reach integer. If the index you are on is past that reach, stop. A BFS works and is the same idea with more code.

</details>

Work through the subpattern folders in order. Each one has its own README with the template, then four questions.
