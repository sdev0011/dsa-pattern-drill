# 10. Graphs

**Signal.** Cells, prerequisites, connectivity, or a costed path. Name which one before you pick BFS, topo, union-find, or Dijkstra.

```java
// Unweighted: BFS, mark when you enqueue.
// Dependencies: indegree 0 queue. Leftover nodes mean a cycle.
// Connectivity with unions only: union-find, not a DFS you then throw away.
// Non-negative weights: Dijkstra, drop stale heap pairs.
// 0/1 weights: deque, not a heap.
```

## 10.1 BFS and flood fill

- **Signal:** Shortest path in an unweighted graph or grid, multi-source spread, or connected components of cells.
- **Invariant:** A node is marked when it is enqueued, not when it is dequeued. Otherwise the same node enters the queue many times.
- **Pitfall:** Using DFS for an unweighted shortest path. DFS does not explore in distance order. Also treating a blocked cell as distance 0.
- **Mutation:** Moving onto a cell has cost 0 or 1. Plain BFS is wrong. 0-1 BFS (deque) is the replacement, in the shortest-path subpattern.

> **Choose this, not the neighbour, when...**  
> Choose plain BFS only when every move costs the same. The moment one move is free (cost 0) or cheaper, BFS order is no longer distance order.  
> 0/1 costs → 0-1 BFS with a deque. General non-negative costs → Dijkstra.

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

Trace: `edges 0-1, 0-2, 1-3, 2-3, src 0`

| move | state |
|---|---|
| pop 0 | dist[1]=1, dist[2]=1 (marked on enqueue) |
| pop 1 | dist[3]=2 |
| pop 2 | 3 already marked → not enqueued twice |
| done | dist = [0, 1, 1, 2] |

Drills:

- [Number of Islands](../../src/main/java/drill/p10_graphs/s1_bfs/NumberOfIslands.java) (Medium): O(rows * cols) time
- [Rotting Oranges](../../src/main/java/drill/p10_graphs/s1_bfs/RottingOranges.java) (Medium): O(rows * cols) time
- [Word Ladder](../../src/main/java/drill/p10_graphs/s1_bfs/WordLadder.java) (Hard): O(N * L^2) time typical
- [Shortest Path in a Binary Matrix](../../src/main/java/drill/p10_graphs/s1_bfs/ShortestPathInBinaryMatrix.java) (Medium): O(rows * cols) time

## 10.2 Topological order

- **Signal:** Prerequisites, a recipe, or alien letter order. An edge u -> v means u must come before v.
- **Invariant:** indegree counts remaining unmet prerequisites. A node enters the queue only when that count hits zero. If the output is shorter than n, some cycle never released its nodes.
- **Pitfall:** Building the edge in the wrong direction and then trusting a queue that still empties. Also, for alien order, a longer word followed by its own prefix is invalid even with no cycle.
- **Mutation:** You may take at most W ready nodes per step. Same Kahn loop, but each round pops at most W zeros. That round count is the number of terms.

```java
int[] indeg = new int[n];
List<Integer>[] g = new List[n];
for (int i = 0; i < n; i++) g[i] = new ArrayList<>();
// edge before -> after
for (int[] e : prereq) {
    g[e[0]].add(e[1]);
    indeg[e[1]]++;
}
Queue<Integer> q = new ArrayDeque<>();
for (int i = 0; i < n; i++) if (indeg[i] == 0) q.offer(i);
List<Integer> order = new ArrayList<>();
while (!q.isEmpty()) {
    int u = q.poll();
    order.add(u);
    for (int v : g[u]) if (--indeg[v] == 0) q.offer(v);
}
// order.size() < n  =>  cycle
// Longest path in a DAG: process in this order,
// dp[v] = max(dp[v], dp[u] + weight(u, v)).
```

Trace: `0→1, 0→2, 1→3, 2→3`

| move | state |
|---|---|
| indeg | [0, 1, 1, 2] · queue [0] |
| pop 0 | indeg 1,2 → 0 · queue [1, 2] |
| pop 1, pop 2 | indeg[3] 2 → 1 → 0 · queue [3] |
| pop 3 | order [0,1,2,3] · size 4 = n, no cycle |

Drills:

- [Course Schedule](../../src/main/java/drill/p10_graphs/s2_topo/CourseSchedule.java) (Medium): O(n + e) time
- [Course Schedule II](../../src/main/java/drill/p10_graphs/s2_topo/CourseScheduleII.java) (Medium): O(n + e) time
- [Alien Dictionary](../../src/main/java/drill/p10_graphs/s2_topo/AlienDictionary.java) (Hard): O(total letters) time
- [Parallel Courses](../../src/main/java/drill/p10_graphs/s2_topo/ParallelCourses.java) (Medium): O(n + e) time

## 10.3 Union-find

- **Signal:** Merge sets, count components, or reject the edge that closes a cycle. You do not need a path, only membership.
- **Invariant:** find compresses the parent pointer on the way out. union attaches the shorter rank under the taller one and returns false when they were already the same root.
- **Pitfall:** Unioning every pair on a popular key (every user on a device, every email in an account) as an explicit clique. Chain each item to the first item in the group. The component is the same, the edge count is linear.
- **Mutation:** You need the actual shortest path or the list of edges in a component's spanning tree in order. Union-find drops path information. BFS or Kruskal with an edge list is the replacement.

```java
int[] parent = new int[n], rank = new int[n];
for (int i = 0; i < n; i++) parent[i] = i;
int find(int x) {
    if (parent[x] != x) parent[x] = find(parent[x]);
    return parent[x];
}
boolean union(int a, int b) {
    a = find(a); b = find(b);
    if (a == b) return false;
    if (rank[a] < rank[b]) { int t = a; a = b; b = t; }
    parent[b] = a;
    if (rank[a] == rank[b]) rank[a]++;
    return true;
}
// Components left = n - successfulUnions, if you started from n isolated nodes.
```

Trace: `n = 4`

| move | state |
|---|---|
| union(0,1) | parent[1]=0 · true |
| union(2,3) | parent[3]=2 · true |
| union(1,3) | roots 0, 2 · parent[2]=0 · true |
| union(0,2) | same root → false (cycle edge) · components 4 − 3 = 1 |

Drills:

- [Number of Provinces](../../src/main/java/drill/p10_graphs/s3_uf/NumberOfProvinces.java) (Medium): O(n^2) time to read the matrix
- [Redundant Connection](../../src/main/java/drill/p10_graphs/s3_uf/RedundantConnection.java) (Medium): O(n) nearly, with inverse Ackermann
- [Accounts Merge](../../src/main/java/drill/p10_graphs/s3_uf/AccountsMerge.java) (Medium): O(n log n) to sort the groups
- [Earliest Moment Everyone Becomes Friends](../../src/main/java/drill/p10_graphs/s3_uf/EarliestMomentEveryoneBecomesFriends.java) (Medium): O(n log n) to sort logs

## 10.4 Weighted shortest path

- **Signal:** Edges have a cost. Non-negative: Dijkstra. Only 0 and 1: a deque. At most k edges: relax all edges k times, because a heap ignores the hop limit.
- **Invariant:** dist[u] is the best cost known. A heap pair whose distance is worse than dist[u] is stale and must be skipped. Never decrease a key in place unless you really implemented that.
- **Pitfall:** Dijkstra on a graph that can have a negative edge. It will look correct on the sample. Also int overflow on dist + weight when dist is Integer.MAX_VALUE; use long, or skip a node you have not reached.
- **Mutation:** The cost of a path is the maximum edge on it, not the sum (path with minimum effort). The relaxation becomes max(dist[u], edge) < dist[v]. The heap structure stays.

> **Choose this, not the neighbour, when...**  
> Choose Dijkstra when edge weights are arbitrary non-negative numbers. Choose 0-1 BFS (deque) when every weight is 0 or 1: same first-pop guarantee, no log factor.  
> Choose plain BFS only when every edge costs the same.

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

Trace: `0→1 w4, 0→2 w1, 2→1 w2, 1→3 w1`

| move | state |
|---|---|
| pop (0,0) | dist[1]=4, dist[2]=1 |
| pop (1,2) | dist[1] 4 → 3 |
| pop (3,1) | dist[3]=4 |
| pop (4,1) | 4 ≠ dist[1]=3 → stale, skip · dist [0,3,1,4] |

Drills:

- [Network Delay Time](../../src/main/java/drill/p10_graphs/s4_short/NetworkDelayTime.java) (Medium): O((n + e) log n) time
- [Path With Minimum Effort](../../src/main/java/drill/p10_graphs/s4_short/PathWithMinimumEffort.java) (Medium): O(nm log (nm)) time
- [Cheapest Flights Within K Stops](../../src/main/java/drill/p10_graphs/s4_short/CheapestFlightsWithinKStops.java) (Medium): O(k * e) time
- [Minimum Obstacle Removal](../../src/main/java/drill/p10_graphs/s4_short/MinimumObstacleRemoval.java) (Hard): O(nm) time
