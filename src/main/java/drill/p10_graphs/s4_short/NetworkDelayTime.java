package drill.p10_graphs.s4_short;

import java.util.*;
import drill.common.*;

/*
 * Network Delay Time  (Medium)
 * Pattern: Graphs  >  Weighted shortest path
 *
 * PROBLEM
 * There are n network nodes labelled 1 to n. Each times[i] = {u, v, w} is a directed edge:
 * a signal sent from u reaches v after w time units.
 *
 * A signal starts at node k. Return the time it takes for every node to receive it, or -1
 * if some node never does.
 *
 * HINT
 * Directed graph, non-negative travel times. Time for a signal from k to reach every node,
 * or -1 if some node is unreachable. That is the max finite Dijkstra distance.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  times = {{2, 1, 1}, {2, 3, 1}, {3, 4, 1}}, n = 4, k = 2
 *     Output: 2
 *     Explanation: From node 2 the signal reaches 1 and 3 at time 1, then 4 at time 2.
 *
 *   Example 2
 *     Input:  times = {{1, 2, 1}}, n = 2, k = 1
 *     Output: 1
 *
 * CONSTRAINTS
 *   - 1 <= k <= n <= 100
 *   - 1 <= times.length <= 6000
 *   - 1 <= u, v <= n, u != v
 *   - 0 <= w <= 100
 *   - no repeated (u, v) pair
 *
 * Target: O((n + e) log n) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * The cost of a path is the maximum edge on it, not the sum (path with minimum effort). The
 * relaxation becomes max(dist[u], edge) < dist[v]. The heap structure stays.
 *   Which line of your code breaks?
 */
public class NetworkDelayTime {
    public int networkDelayTime(int[][] times, int n, int k) {
        throw new UnsupportedOperationException("TODO");
    }
}
