# Binary trees > Root-to-node paths

> **Signal:** Path sum, root-to-leaf numbers, or any count of downward paths. The path is a chain that prefixes can identify.  
> **Invariant (say this before you code):** On the way down, the prefix sum (or the number built so far) includes this node. On the way up, you undo that contribution before the sibling sees it.

## The idea

Pass information **down** as parameters: the running sum, or the number built so far. When you reach a leaf (or any node, for downward-path counting), check the condition. For "any downward path with sum k", combine this with prefix sums: keep a map of the prefix sums on the current root-to-node path, query `sum - k`, then remove this node's prefix before you return so that sibling subtrees do not see it.

## When to use it

- Path Sum (root to leaf), Sum Root to Leaf Numbers, pseudo-palindromic paths.
- Path Sum III (downward paths starting anywhere): prefix sums on the path plus undo.

## Step by step

1. `dfs(node, carried)`: if node is null, return.
2. Update carried with node.val (sum += val, num = num * 10 + val, mask ^= 1 << val).
3. If node is a leaf: check the condition and return.
4. Recurse left and right with the updated value.
5. For the prefix-map version: query, insert, recurse, then decrement (and delete at 0) before returning.

## Loop condition and pointer moves

- A leaf is `left == null && right == null`. A null child is not a leaf.
- Java passes ints by value, so the "undo" for sums happens automatically; a shared map needs an explicit undo.

## Java template

```java
int dfs(TreeNode n, long sum, int target, Map<Long, Integer> seen) {
    if (n == null) return 0;
    sum += n.val;
    int count = seen.getOrDefault(sum - target, 0);
    seen.merge(sum, 1, Integer::sum);
    count += dfs(n.left, sum, target, seen);
    count += dfs(n.right, sum, target, seen);
    int leftCount = seen.get(sum) - 1;
    if (leftCount == 0) seen.remove(sum);
    else seen.put(sum, leftCount);
    return count;
}
// Call with seen = {0L: 1} and sum = 0.
// Root-to-leaf number: pass curr * 10 + n.val, add it only at a leaf.
```

## Worked trace

Input: `1 → 2 → 1 (left chain), target 3, seen {0:1}`

| Move | State after the move |
|---|---|
| node 1 | sum 1 · query −2 → 0 · seen {0,1} |
| node 2 | sum 3 · query 0 → 1 (1→2) · seen {0,1,3} |
| node 1 | sum 4 · query 1 → 1 (2→1) · count 2 |
| unwind | remove 4, 3, 1 so siblings never see them |

## Common mistakes

- Checking the condition at a null child, which counts a fake leaf.
- Forgetting to undo the map entry, so a sibling subtree sees prefixes that are not on its path.
- Using int for sums that can reach 10^9 * depth.
- A hashmap merge that inserts -1 when the key is absent. Undo with get-and-decrement, and remove the key at zero. Seed the map with 0 -> 1 for Path Sum III.

## Complexity

O(n) time, O(h) stack (plus O(h) map).

## Mutation to practise after the questions

Paths may bend through a parent (maximum path sum). A root-to-node prefix cannot represent that. Use the DFS return-plus-global template.

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [Path Sum](PathSum.java) | Easy | Does any root-to-leaf path sum to target? A null child is not a failed leaf. Check the leaf, then subtract on the way back if you mutate a remaining sum. | O(n) time |
| 2 | [Path Sum III](PathSumIII.java) | Medium | Count downward paths (parent toward child, not necessarily from the root) that sum to target. Prefix map on the current root-to-node chain, undone on the way up. Values may be negative, so do not prune by comparing to the target. | O(n) time |
| 3 | [Sum Root to Leaf Numbers](SumRootToLeafNumbers.java) | Medium | Each root-to-leaf path is a decimal number. Sum those numbers. Pass the number built so far; add it only when both children are null. | O(n) time |
| 4 | [Pseudo-Palindromic Paths](PseudoPalindromicPaths.java) | Medium | A root-to-leaf path is good when at most one node value has an odd count. A bitset of parity (xor a mask 1 << val) is enough because values are 1..9. Check the leaf. | O(n) time |
