# 10. Graphs

**When you see this:** Cells, prerequisites, connectivity, or a costed path. Name which one before you pick BFS, topo, union-find, or Dijkstra.

## The shared shape

```java
// Unweighted: BFS, mark when you enqueue.
// Dependencies: indegree 0 queue. Leftover nodes mean a cycle.
// Connectivity with unions only: union-find, not a DFS you then throw away.
// Non-negative weights: Dijkstra, drop stale heap pairs.
// 0/1 weights: deque, not a heap.
```

## Which subpattern?

**BFS / flood fill** for grids, connected components, and shortest paths when every step costs the same. **Topological order** for prerequisites and orderings. **Union-find** when you only need "are these connected?" while merging groups. **Weighted shortest path** when steps cost different amounts: Dijkstra, 0-1 BFS, or k-limited relaxation.

| Subpattern | Reach for it when |
|---|---|
| [BFS and flood fill](s1_bfs/README.md) | Shortest path in an unweighted graph or grid, multi-source spread, or connected components of cells. |
| [Topological order](s2_topo/README.md) | Prerequisites, a recipe, or alien letter order. An edge u -> v means u must come before v. |
| [Union-find](s3_uf/README.md) | Merge sets, count components, or reject the edge that closes a cycle. You do not need a path, only membership. |
| [Weighted shortest path](s4_short/README.md) | Edges have a cost. Non-negative: Dijkstra. Only 0 and 1: a deque. At most k edges: relax all edges k times, because a heap ignores the hop limit. |

## Recognition check

> Courses with prerequisite pairs. Return any valid order, or report that a cycle makes it impossible.

<details><summary>Answer</summary>

Topological order. Kahn's algorithm: indegree zero queue. If the order is shorter than n, the missing nodes are in a cycle.

</details>

Work through the subpattern folders in order. Each one has its own README with the template, then four questions.
