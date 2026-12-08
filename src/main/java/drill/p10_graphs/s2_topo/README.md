# Graphs > Topological order

> **Signal:** Prerequisites, a recipe, or alien letter order. An edge u -> v means u must come before v.  
> **Invariant (say this before you code):** indegree counts remaining unmet prerequisites. A node enters the queue only when that count hits zero. If the output is shorter than n, some cycle never released its nodes.

## The idea

An edge u -> v means "u before v". Count each node's **indegree**: how many unfinished prerequisites it has. Every node with indegree 0 can go now, so put those in a queue. Take one out, add it to the order, and "finish" its outgoing edges by decrementing each neighbour's indegree; any neighbour that hits 0 joins the queue. If some nodes never reach indegree 0, they are stuck in a cycle. This is Kahn's algorithm.

## When to use it

- Course schedule, build order, recipe steps, alien dictionary.
- Longest path in a DAG (process nodes in topological order).
- "Minimum semesters" when every ready course can run at once = the number of Kahn rounds.

## Step by step

1. Build the adjacency list **in the before -> after direction**, and fill `indeg`.
2. Queue every node with indeg 0.
3. While the queue is not empty: `u = poll`; add u to the order; for each v of u: `if (--indeg[v] == 0) offer(v)`.
4. If the order has fewer than n nodes, there is a cycle.

## Loop condition and pointer moves

- Rounds: snapshot the queue size to process one "semester" at a time.
- Read the input format carefully: LeetCode Course Schedule gives `{course, prereq}`, so the edge is prereq -> course.

## Java template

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

## Worked trace

Input: `0→1, 0→2, 1→3, 2→3`

| Move | State after the move |
|---|---|
| indeg | [0, 1, 1, 2] · queue [0] |
| pop 0 | indeg 1,2 → 0 · queue [1, 2] |
| pop 1, pop 2 | indeg[3] 2 → 1 → 0 · queue [3] |
| pop 3 | order [0,1,2,3] · size 4 = n, no cycle |

## Common mistakes

- Building edges in the wrong direction, which creates fake cycles or wrong orders.
- Alien dictionary: a word followed by its own prefix ("abc", "ab") is invalid.
- Building the edge in the wrong direction and then trusting a queue that still empties. Also, for alien order, a longer word followed by its own prefix is invalid even with no cycle.

## Complexity

O(V + E) time and memory.

## Mutation to practise after the questions

You may take at most W ready nodes per step. Same Kahn loop, but each round pops at most W zeros. That round count is the number of terms.

## Questions in this folder

Solve them in this order. Each file has the full problem, examples and constraints; run its test with `mvn test -Dtest=<ClassName>Test`.

| # | Question | Level | What it practises | Target |
|---|---|---|---|---|
| 1 | [Course Schedule](CourseSchedule.java) | Medium | Can you finish every course? Return false when Kahn's order is shorter than n. DFS colors (white/gray/black) are the other correct detector. | O(n + e) time |
| 2 | [Course Schedule II](CourseScheduleII.java) | Medium | Return any valid order, or an empty array if it is impossible. The Kahn output is the order. A priority queue instead of a plain queue gives the lexicographically smallest order. | O(n + e) time |
| 3 | [Alien Dictionary](AlienDictionary.java) | Hard | Sorted dictionary of words. Derive one letter order. Compare adjacent words for the first difference and add that precedence edge. If a word is a proper prefix of the previous word, the input is invalid. | O(total letters) time |
| 4 | [Parallel Courses](ParallelCourses.java) | Medium | Minimum semesters if every ready course can run in the same semester. That is the longest chain of prerequisites, which equals the number of Kahn rounds when you pop the whole queue each round. It is not n minus something. | O(n + e) time |
