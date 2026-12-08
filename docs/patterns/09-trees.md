# 9. Binary trees

**Signal.** The input is a tree. The answer combines children, walks level by level, or counts paths.

```java
int dfs(TreeNode n) {
    if (n == null) return base;
    int L = dfs(n.left);
    int R = dfs(n.right);
    best = considerPathThrough(n, L, R); // does not go to the parent
    return whatParentMayExtend(n, L, R);  // a single chain upward
}
```

## 9.1 DFS return plus global

- **Signal:** Depth, diameter, balance, LCA, or a path that may bend through the current node.
- **Invariant:** The return value is only what the parent can use. A path that bends (left + node + right) is recorded globally and is not returned, or the parent would fork it again.
- **Pitfall:** Returning left + right + node as the upward chain. That path cannot be extended. Also treating null as a leaf in the diameter, which adds a phantom edge.
- **Mutation:** The tree is an n-ary graph with cycles. The recursion is no longer a tree DFS. Mark visited, or you will not terminate.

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

Trace: `−10 (9, 20 (15, 7))`

| move | state |
|---|---|
| leaves | chain 9, 15, 7 · best 15 |
| node 20 | bend 15 + 20 + 7 = 42 → best 42 · return 35 |
| node −10 | bend 9 − 10 + 35 = 34 · best stays 42 |

Drills:

- [Diameter of Binary Tree](../../src/main/java/drill/p09_trees/s1_dfs/DiameterOfBinaryTree.java) (Easy): O(n) time
- [Balanced Binary Tree](../../src/main/java/drill/p09_trees/s1_dfs/BalancedBinaryTree.java) (Easy): O(n) time
- [Lowest Common Ancestor](../../src/main/java/drill/p09_trees/s1_dfs/LowestCommonAncestor.java) (Medium): O(n) time, O(h) stack
- [Binary Tree Maximum Path Sum](../../src/main/java/drill/p09_trees/s1_dfs/BinaryTreeMaximumPathSum.java) (Hard): O(n) time

## 9.2 Level BFS

- **Signal:** Level order, the rightmost node of each level, the minimum depth, or anything that says row or level.
- **Invariant:** Snapshot the queue size before the inner loop. Everything you pop in that inner loop is one level. Children are the next level.
- **Pitfall:** Not snapshotting size, so the level never ends. Marking a binary tree node visited is unnecessary and usually a sign you thought it was a graph.
- **Mutation:** Edge weights appear. Level order is no longer distance. Switch to Dijkstra or 0-1 BFS.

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

Trace: `1 (2 (·, 5), 3 (·, 4))`

| move | state |
|---|---|
| level size 1 | [1] → right side 1 |
| level size 2 | [2, 3] → right side 3 |
| level size 2 | [5, 4] → right side 4 · view [1,3,4] |

Drills:

- [Binary Tree Level Order Traversal](../../src/main/java/drill/p09_trees/s2_bfs/LevelOrderTraversal.java) (Medium): O(n) time
- [Binary Tree Right Side View](../../src/main/java/drill/p09_trees/s2_bfs/RightSideView.java) (Medium): O(n) time
- [Zigzag Level Order](../../src/main/java/drill/p09_trees/s2_bfs/ZigzagLevelOrder.java) (Medium): O(n) time
- [Minimum Depth of Binary Tree](../../src/main/java/drill/p09_trees/s2_bfs/MinimumDepth.java) (Easy): O(n) time

## 9.3 Root-to-node paths

- **Signal:** Path sum, root-to-leaf numbers, or any count of downward paths. The path is a chain that prefixes can identify.
- **Invariant:** On the way down, the prefix sum (or the number built so far) includes this node. On the way up, you undo that contribution before the sibling sees it.
- **Pitfall:** A hashmap merge that inserts -1 when the key is absent. Undo with get-and-decrement, and remove the key at zero. Seed the map with 0 -> 1 for Path Sum III.
- **Mutation:** Paths may bend through a parent (maximum path sum). A root-to-node prefix cannot represent that. Use the DFS return-plus-global template.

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

Trace: `1 → 2 → 1 (left chain), target 3, seen {0:1}`

| move | state |
|---|---|
| node 1 | sum 1 · query −2 → 0 · seen {0,1} |
| node 2 | sum 3 · query 0 → 1 (1→2) · seen {0,1,3} |
| node 1 | sum 4 · query 1 → 1 (2→1) · count 2 |
| unwind | remove 4, 3, 1 so siblings never see them |

Drills:

- [Path Sum](../../src/main/java/drill/p09_trees/s3_path/PathSum.java) (Easy): O(n) time
- [Path Sum III](../../src/main/java/drill/p09_trees/s3_path/PathSumIII.java) (Medium): O(n) time
- [Sum Root to Leaf Numbers](../../src/main/java/drill/p09_trees/s3_path/SumRootToLeafNumbers.java) (Medium): O(n) time
- [Pseudo-Palindromic Paths](../../src/main/java/drill/p09_trees/s3_path/PseudoPalindromicPaths.java) (Medium): O(n) time
