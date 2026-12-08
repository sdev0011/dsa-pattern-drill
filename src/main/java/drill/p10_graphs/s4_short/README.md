# Graphs > Weighted shortest path

> **Signal:** Edges have a cost. Non-negative: Dijkstra. Only 0 and 1: a deque. At most k edges: relax all edges k times, because a heap ignores the hop limit.  
> **Invariant (say this before you code):** dist[u] is the best cost known. A heap pair whose distance is worse than dist[u] is stale and must be skipped. Never decrease a key in place unless you really implemented that.

## The idea

When edges have costs, BFS order is no longer distance order. **Dijkstra**: keep a min-heap of (distance, node). Pop the closest unfinished node, and **relax** each edge: if `dist[u] + w < dist[v]`, update `dist[v]` and push it. A popped pair whose distance is worse than `dist[node]` is stale; skip it. Variations:
- Costs only 0 or 1: **0-1 BFS** with a deque (push cost-0 moves to the front and cost-1 moves to the back).
- At most k edges: relax all edges k + 1 times from a copy of dist (Bellman-Ford rounds). A plain Dijkstra ignores the hop limit.

## When to use it

- Network delay, cheapest path, minimum effort (cost = max step instead of sum).
- Grids where some moves are free and others cost 1.

## Step by step

1. `dist[]` = infinity (Long.MAX_VALUE); `dist[src] = 0`; push (0, src).
2. Poll (d, u). If `d != dist[u]`, skip (stale).
3. For each edge (u, v, w): `nd = d + w`; if `nd < dist[v]`: `dist[v] = nd`; push (nd, v).
4. The answer is `dist[target]` (or the max over all nodes).

## Loop condition and pointer moves

- Never decrease a key in place; push a new pair and skip stale ones.
- For "minimum effort", replace `d + w` with `max(d, w)`; everything else stays the same.

## Java template

```java
long[] dist = new long[n];
Arrays.fill(dist, Long.MAX_VALUE);
dist[src] = 0;
PriorityQueue<long[]> pq = new PriorityQueue<>(Comparator.comparingLong(e -> e[0]));
pq.offer(new long[] { 0L, src });
while (!pq.isEmpty()) {
    long[] cur = pq.poll();
    int u = (int) cur[1];
    if (cur[0] != dist[u]) continue;
    for (int[] e : g[u]) { // e = {v, w}
        long nd = cur[0] + e[1];
        if (nd < dist[e[0]]) {
            dist[e[0]] = nd;
            pq.offer(new long[] { nd, e[0] });
        }
    }
}

// 0-1 BFS: deque. Weight 0 pushes front, weight 1 pushes back. No heap.
// At most k stops (k + 1 edges): clone dist each round and relax every edge
// from the previous round's dist, k + 1 times. A plain Dijkstra drops the hop cap.
```

## Worked trace

Input: `0→1 w4, 0→2 w1, 2→1 w2, 1→3 w1`

| Move | State after the move |
|---|---|
| pop (0,0) | dist[1]=4, dist[2]=1 |
| pop (1,2) | dist[1] 4 → 3 |
| pop (3,1) | dist[3]=4 |
| pop (4,1) | 4 ≠ dist[1]=3 → stale, skip · dist [0,3,1,4] |

## Common mistakes

- Dijkstra with negative edges: it looks right on small examples and is wrong in general.
- Overflow from adding to Integer.MAX_VALUE; use long, or skip unreached nodes.
- Using Dijkstra for "at most k stops".
- Dijkstra on a graph that can have a negative edge. It will look correct on the sample. Also int overflow on dist + weight when dist is Integer.MAX_VALUE; use long, or skip a node you have not reached.

## Complexity

Dijkstra O((V + E) log V). 0-1 BFS O(V + E). k rounds O(k * E).

## Choose this, not BFS and flood fill, when...

- Choose Dijkstra when edge weights are arbitrary non-negative numbers. Choose 0-1 BFS (deque) when every weight is 0 or 1: same first-pop guarantee, no log factor.
- Choose plain BFS only when every edge costs the same.

## Mutation to practise after the questions

The cost of a path is the maximum edge on it, not the sum (path with minimum effort). The relaxation becomes max(dist[u], edge) < dist[v]. The heap structure stays.

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [Network Delay Time](NetworkDelayTime.java) | Medium | Directed graph, non-negative travel times. Time for a signal from k to reach every node, or -1 if some node is unreachable. That is the max finite Dijkstra distance. | O((n + e) log n) time |
| 2 | [Path With Minimum Effort](PathWithMinimumEffort.java) | Medium | Grid, move 4 ways. Effort of a path is the maximum absolute height difference along it. Minimize that effort. Same heap, but the relaxation is max(soFar, \|h[u]-h[v]\|), not a sum. | O(nm log (nm)) time |
| 3 | [Cheapest Flights Within K Stops](CheapestFlightsWithinKStops.java) | Medium | At most k stops. Plain Dijkstra can return a cheaper path that uses too many flights. Relax all edges k + 1 rounds from a cloned distance array, or put stops-used in the state. | O(k * e) time |
| 4 | [Minimum Obstacle Removal](MinimumObstacleRemoval.java) | Hard | Grid, removing an obstacle costs 1, an empty step costs 0. Shortest path. 0-1 BFS. Dijkstra is correct and slower; plain BFS is wrong. | O(nm) time |
