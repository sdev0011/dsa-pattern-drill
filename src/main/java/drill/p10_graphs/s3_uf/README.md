# Graphs > Union-find

> **Signal:** Merge sets, count components, or reject the edge that closes a cycle. You do not need a path, only membership.  
> **Invariant (say this before you code):** find compresses the parent pointer on the way out. union attaches the shorter rank under the taller one and returns false when they were already the same root.

## The idea

Union-find (also called disjoint set union) keeps every element in a group, represented by a root. `find(x)` follows parent pointers to the root, and path compression makes every node on the way point straight at the root. `union(a, b)` joins two groups by attaching one root under the other. If a and b already have the same root, union returns false: that edge closes a cycle.

## When to use it

- Count connected components while edges arrive over time.
- Find the edge that closes a cycle; merge accounts that share an email.
- "Earliest time everyone is connected."

## Step by step

1. `parent[i] = i` for every i (each element is its own group).
2. `find(x)`: if `parent[x] != x`, set `parent[x] = find(parent[x])`; return `parent[x]`.
3. `union(a, b)`: `ra = find(a), rb = find(b)`; if equal, return false; otherwise attach the lower-rank root under the other and return true.
4. Components = n - (number of successful unions).

## Loop condition and pointer moves

- To union a whole group (all users on one device), union each member with the **first** member, not every pair with every pair.

## Java template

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

## Worked trace

Input: `n = 4`

| Move | State after the move |
|---|---|
| union(0,1) | parent[1]=0 · true |
| union(2,3) | parent[3]=2 · true |
| union(1,3) | roots 0, 2 · parent[2]=0 · true |
| union(0,2) | same root → false (cycle edge) · components 4 − 3 = 1 |

## Common mistakes

- Comparing `parent[a] == parent[b]` instead of `find(a) == find(b)`.
- Building O(k^2) pairwise edges for a big group.
- Trying to get a shortest path from union-find: it only answers "connected?".
- Unioning every pair on a popular key (every user on a device, every email in an account) as an explicit clique. Chain each item to the first item in the group. The component is the same, the edge count is linear.

## Complexity

Nearly O(1) per operation (inverse Ackermann). O(n) memory.

## Mutation to practise after the questions

You need the actual shortest path or the list of edges in a component's spanning tree in order. Union-find drops path information. BFS or Kruskal with an edge list is the replacement.

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [Number of Provinces](NumberOfProvinces.java) | Medium | n cities, an adjacency matrix of friendships. Count connected components. Union each edge, or BFS. If the matrix is dense, say the O(n^2) cost of reading it. | O(n^2) time to read the matrix |
| 2 | [Redundant Connection](RedundantConnection.java) | Medium | An undirected tree plus one extra edge. Return the edge that closes the cycle, preferring the one that appears last in the input. union returns false on that edge. | O(n) nearly, with inverse Ackermann |
| 3 | [Accounts Merge](AccountsMerge.java) | Medium | Union emails that appear in the same account. Do not union by name; two people can share a name. Map each email to a name only after the components are known. | O(n log n) to sort the groups |
| 4 | [Earliest Moment Everyone Becomes Friends](EarliestMomentEveryoneBecomesFriends.java) | Medium | Friendship logs in time order. Union as time advances. The answer is the timestamp when only one component remains. If the log ends with more than one component, return -1. | O(n log n) to sort logs |
