# Binary trees > Level BFS

> **Signal:** Level order, the rightmost node of each level, the minimum depth, or anything that says row or level.  
> **Invariant (say this before you code):** Snapshot the queue size before the inner loop. Everything you pop in that inner loop is one level. Children are the next level.

## The idea

Use a queue. Before processing a level, record `size = queue.size()`: exactly that many nodes belong to the current level. Poll them one by one, and push their children, which form the next level. This lets you do "per level" work such as collecting values, taking the last node, or reversing every other level.

## When to use it

- Level order, zigzag, right side view, average of each level.
- Minimum depth (the first leaf you reach is the nearest).

## Step by step

1. If root is null, return an empty result. Otherwise `q.offer(root)`.
2. `while (!q.isEmpty())`: `int sz = q.size()`.
3. `for (i = 0; i < sz; i++)`: `node = q.poll()`; process it; offer its non-null children.
4. After the for loop, one full level is done.

## Loop condition and pointer moves

- Take the size snapshot **before** the inner loop, because the queue grows while you poll.
- Rightmost node of a level: `i == sz - 1`.
- Minimum depth: return as soon as you poll a leaf (both children null).

## Java template

```java
Queue<TreeNode> q = new ArrayDeque<>();
if (root != null) q.offer(root);
while (!q.isEmpty()) {
    int sz = q.size();
    for (int i = 0; i < sz; i++) {
        TreeNode n = q.poll();
        if (i == sz - 1) { /* n is the right side of this level */ }
        if (n.left != null) q.offer(n.left);
        if (n.right != null) q.offer(n.right);
    }
}
// Minimum depth: return on the first leaf you pop, using the level index.
// A missing child is not a leaf. A leaf has neither child.
// Zigzag: keep a level list and reverse every other level. Do not reverse the queue.
```

## Worked trace

Input: `1 (2 (·, 5), 3 (·, 4))`

| Move | State after the move |
|---|---|
| level size 1 | [1] → right side 1 |
| level size 2 | [2, 3] → right side 3 |
| level size 2 | [5, 4] → right side 4 · view [1,3,4] |

## Common mistakes

- Not snapshotting the size, so levels mix.
- Treating a node with one child as a leaf.
- Reversing the queue for zigzag instead of reversing (or front-inserting into) the level list.
- Not snapshotting size, so the level never ends. Marking a binary tree node visited is unnecessary and usually a sign you thought it was a graph.

## Complexity

O(n) time, O(width) memory for the queue.

## Mutation to practise after the questions

Edge weights appear. Level order is no longer distance. Switch to Dijkstra or 0-1 BFS.

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [Binary Tree Level Order Traversal](LevelOrderTraversal.java) | Medium | Return a list per level, left to right. Snapshot the queue size. | O(n) time |
| 2 | [Binary Tree Right Side View](RightSideView.java) | Medium | The last node of each level, as seen from the right. Same BFS. A DFS that visits right first and records the first time you reach a depth is the other valid answer. | O(n) time |
| 3 | [Zigzag Level Order](ZigzagLevelOrder.java) | Medium | Alternate the direction each level. Collect the level normally and reverse odd levels, or use a deque and push on opposite ends. Do not reverse the queue of nodes still to visit. | O(n) time |
| 4 | [Minimum Depth of Binary Tree](MinimumDepth.java) | Easy | Shortest path in nodes from the root down to a leaf. BFS returns at the first leaf. A one-child node is not a leaf. | O(n) time |
