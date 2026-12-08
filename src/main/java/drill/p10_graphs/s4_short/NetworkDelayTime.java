package drill.p10_graphs.s4_short;

import java.util.*;
import drill.common.*;

/*
 * Network Delay Time  (Medium)
 * Pattern: Graphs  >  Weighted shortest path
 *
 * Directed graph, non-negative travel times. Time for a signal from k to reach every node,
 * or -1 if some node is unreachable. That is the max finite Dijkstra distance.
 *
 * CONTRACT
 * Nodes 1..n. times[i] = {u, v, w}: a directed edge u -> v taking w >= 0. A signal starts
 * at k. Return the time until every node has it, or -1 if some node never does.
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
