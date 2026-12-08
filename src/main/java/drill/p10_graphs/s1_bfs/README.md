# Graphs > BFS and flood fill

> **Signal:** Shortest path in an unweighted graph or grid, multi-source spread, or connected components of cells.  
> **Invariant (say this before you code):** A node is marked when it is enqueued, not when it is dequeued. Otherwise the same node enters the queue many times.

## The idea

BFS explores the graph in rings: first everything 1 step from the start, then everything 2 steps away, and so on. So the first time BFS reaches a node is along a shortest path, as long as every step costs the same. Mark a node as visited **when you add it to the queue**, so it is never added twice. For multi-source problems (rotting oranges), put every source in the queue at distance 0 before starting.

Flood fill (DFS or BFS) on a grid marks every cell of one connected region; counting how many times you start a flood counts the regions.

## When to use it

- Shortest path in an unweighted graph or grid; minimum number of moves.
- Number of islands or connected components; spreading processes (rot, fire, infection).

## Step by step

1. `dist` array filled with -1; `dist[src] = 0`; `q.offer(src)`.
2. While the queue is not empty: `u = q.poll()`.
3. For every neighbour v of u: if `dist[v] == -1`: `dist[v] = dist[u] + 1`; `q.offer(v)`.
4. On a grid, the neighbours are the 4 (or 8) cells that are in bounds and open.

## Loop condition and pointer moves

- Mark on **enqueue**, not on dequeue, otherwise a node can be queued many times.
- For "minutes" or "levels", process the queue level by level (snapshot the size), as in tree BFS.

## Java template

```java
// Distance from src. g[u] is the adjacency list. Undirected: add both ways once.
int[] dist = new int[n];
Arrays.fill(dist, -1);
Queue<Integer> q = new ArrayDeque<>();
q.offer(src);
dist[src] = 0;
while (!q.isEmpty()) {
    int u = q.poll();
    for (int v : g[u]) if (dist[v] == -1) {
        dist[v] = dist[u] + 1;
        q.offer(v);
    }
}

// Multi-source (rotting oranges): offer every source at distance 0 before the loop.
// Grid flood:
void flood(int r, int c) {
    if (r < 0 || c < 0 || r >= rows || c >= cols) return;
    if (seen[r][c] || grid[r][c] == '0') return;
    seen[r][c] = true;
    flood(r + 1, c); flood(r - 1, c); flood(r, c + 1); flood(r, c - 1);
}
```

## Worked trace

Input: `edges 0-1, 0-2, 1-3, 2-3, src 0`

| Move | State after the move |
|---|---|
| pop 0 | dist[1]=1, dist[2]=1 (marked on enqueue) |
| pop 1 | dist[3]=2 |
| pop 2 | 3 already marked → not enqueued twice |
| done | dist = [0, 1, 1, 2] |

## Common mistakes

- Using DFS for a shortest path: DFS does not visit nodes in order of distance.
- Recursing on a 300 x 300 grid can overflow the stack; an explicit stack or queue is safer.
- Forgetting the -1 case (unreachable).
- Using DFS for an unweighted shortest path. DFS does not explore in distance order. Also treating a blocked cell as distance 0.

## Complexity

O(V + E) time, O(V) memory. On a grid: O(rows * cols).

## Choose this, not Weighted shortest path, when...

- Choose plain BFS only when every move costs the same. The moment one move is free (cost 0) or cheaper, BFS order is no longer distance order.
- 0/1 costs → 0-1 BFS with a deque. General non-negative costs → Dijkstra.

## Mutation to practise after the questions

Moving onto a cell has cost 0 or 1. Plain BFS is wrong. 0-1 BFS (deque) is the replacement, in the shortest-path subpattern.

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [Number of Islands](NumberOfIslands.java) | Medium | Grid of 1s and 0s, 4-directional. Count components. Mark cells as seen when you enter them so the recursion does not count an island twice. | O(rows * cols) time |
| 2 | [Rotting Oranges](RottingOranges.java) | Medium | Multi-source BFS from every rotten orange. Each minute is one level. If a fresh orange remains at distance -1, return -1. An isolated fresh orange is not distance 0. | O(rows * cols) time |
| 3 | [Word Ladder](WordLadder.java) | Hard | One letter change per step, each step must be in the word list. Unweighted shortest path. Mark a word when you enqueue it. Building the graph naively is O(N^2 L); bucket words by a blanked pattern. | O(N * L^2) time typical |
| 4 | [Shortest Path in a Binary Matrix](ShortestPathInBinaryMatrix.java) | Medium | 8-directional, cells with 0 are open. Shortest path from the top-left to the bottom-right. Length counts both ends. Blocked start returns -1. | O(rows * cols) time |
