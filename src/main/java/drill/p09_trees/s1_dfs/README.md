# Binary trees > DFS return plus global

> **Signal:** Depth, diameter, balance, LCA, or a path that may bend through the current node.  
> **Invariant (say this before you code):** The return value is only what the parent can use. A path that bends (left + node + right) is recorded globally and is not returned, or the parent would fork it again.

## The idea

Write a recursive function that returns **one value the parent can use**, usually "the best downward chain starting here" (a height or a sum). At each node, first get the left and right results, then:
1. update a **global** answer with anything that bends through this node (left + node + right), and
2. return only the part a parent can extend (node + the better child).

A bending path cannot be extended upward, because that would fork. That is why it goes into the global answer, not the return value.

## When to use it

- Height, diameter, balanced check, lowest common ancestor, maximum path sum.
- "The path may start and end anywhere."

## Step by step

1. Base case: `if (node == null) return 0` (or another neutral value).
2. `L = dfs(node.left)`, `R = dfs(node.right)`.
3. `best = max(best, combine(node, L, R))` (the bent path).
4. `return extend(node, L, R)` (a single chain upward).

## Loop condition and pointer moves

- No loop: the recursion visits each node once.
- For max path sum, use `max(0, child)`, so a negative branch is simply not taken.
- For balanced trees, return -1 to mean "already unbalanced" and stop early.

## Java template

```java
int best = Integer.MIN_VALUE;
int chain(TreeNode n) {
    if (n == null) return 0;
    int L = Math.max(0, chain(n.left));  // drop a negative child for max path sum
    int R = Math.max(0, chain(n.right));
    best = Math.max(best, n.val + L + R);
    return n.val + Math.max(L, R);
}
// Diameter in edges: return depth, and best = max(best, L + R) with null depth 0.
// LCA: return the node if p or q is in this subtree. If both sides return non-null, this node is the LCA.
// Balance: return height, and a side return of -1 means "already unbalanced; stop".
```

## Worked trace

Input: `−10 (9, 20 (15, 7))`

| Move | State after the move |
|---|---|
| leaves | chain 9, 15, 7 · best 15 |
| node 20 | bend 15 + 20 + 7 = 42 → best 42 · return 35 |
| node −10 | bend 9 − 10 + 35 = 34 · best stays 42 |

## Common mistakes

- Returning `left + node + right` to the parent.
- Initialising best to 0 when every value can be negative (use Integer.MIN_VALUE).
- Counting nodes when the question asks for edges (diameter counts edges).
- Returning left + right + node as the upward chain. That path cannot be extended. Also treating null as a leaf in the diameter, which adds a phantom edge.

## Complexity

O(n) time, O(h) stack, where h is the tree height.

## Mutation to practise after the questions

The tree is an n-ary graph with cycles. The recursion is no longer a tree DFS. Mark visited, or you will not terminate.

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [Diameter of Binary Tree](DiameterOfBinaryTree.java) | Easy | Longest path in edges between any two nodes. The bend is recorded at each node as leftHeight + rightHeight. Return the height upward, not the diameter. | O(n) time |
| 2 | [Balanced Binary Tree](BalancedBinaryTree.java) | Easy | A tree is balanced when every node's subtrees differ in height by at most 1. Return -1 from a subtree that is already bad so you do not keep walking. | O(n) time |
| 3 | [Lowest Common Ancestor](LowestCommonAncestor.java) | Medium | Distinct existing nodes p and q. If this template is for a BST, the values decide the side and you do not need a full recursion. Know which prompt you were given. | O(n) time, O(h) stack |
| 4 | [Binary Tree Maximum Path Sum](BinaryTreeMaximumPathSum.java) | Hard | A path may start and end anywhere. Negative children are refused. The bend is global; the return is one chain. An all-negative tree must still return the largest node. | O(n) time |
