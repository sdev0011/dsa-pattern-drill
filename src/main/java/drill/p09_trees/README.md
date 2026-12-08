# 9. Binary trees

**When you see this:** The input is a tree. The answer combines children, walks level by level, or counts paths.

## The shared shape

```java
int dfs(TreeNode n) {
    if (n == null) return base;
    int L = dfs(n.left);
    int R = dfs(n.right);
    best = considerPathThrough(n, L, R); // does not go to the parent
    return whatParentMayExtend(n, L, R);  // a single chain upward
}
```

## Which subpattern?

**DFS return + global** when a node's answer combines its children (height, diameter, LCA, path that bends). **Level BFS** when the question says level, row, depth, or "nearest". **Root-to-node paths** when you carry something down a path (a running sum, a number being built) and undo it on the way back up.

| Subpattern | Reach for it when |
|---|---|
| [DFS return plus global](s1_dfs/README.md) | Depth, diameter, balance, LCA, or a path that may bend through the current node. |
| [Level BFS](s2_bfs/README.md) | Level order, the rightmost node of each level, the minimum depth, or anything that says row or level. |
| [Root-to-node paths](s3_path/README.md) | Path sum, root-to-leaf numbers, or any count of downward paths. The path is a chain that prefixes can identify. |

## Recognition check

> Binary tree. The maximum sum of a path that may start and end at any nodes and may bend once.

<details><summary>Answer</summary>

DFS. The value returned to the parent is a single chain. The bend (left + node + right) is recorded globally and is not returned.

</details>

Work through the subpattern folders in order. Each one has its own README with the template, then four questions.
