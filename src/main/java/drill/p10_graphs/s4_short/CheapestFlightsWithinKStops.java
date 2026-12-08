package drill.p10_graphs.s4_short;

import java.util.*;
import drill.common.*;

/*
 * Cheapest Flights Within K Stops  (Medium)
 * Pattern: Graphs  >  Weighted shortest path
 *
 * PROBLEM
 * There are n cities and a list of flights {from, to, price}. Return the cheapest price
 * from src to dst using at most k stops (at most k + 1 flights). If no such route exists,
 * return -1.
 *
 * HINT
 * At most k stops. Plain Dijkstra can return a cheaper path that uses too many flights.
 * Relax all edges k + 1 rounds from a cloned distance array, or put stops-used in the
 * state.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  n = 4, flights = {{0, 1, 100}, {1, 2, 100}, {2, 0, 100}, {1, 3, 600}, {2, 3, 200}}, src = 0, dst = 3, k = 1
 *     Output: 700
 *     Explanation: 0 -> 1 -> 3 costs 700 with one stop. 0 -> 1 -> 2 -> 3 costs 400 but
 *     uses two stops, which is too many.
 *
 *   Example 2
 *     Input:  n = 3, flights = {{0, 1, 100}, {1, 2, 100}, {0, 2, 500}}, src = 0, dst = 2, k = 1
 *     Output: 200
 *
 * CONSTRAINTS
 *   - 1 <= n <= 100
 *   - 0 <= flights.length <= n * (n - 1) / 2
 *   - 0 <= from, to < n, from != to
 *   - 1 <= price <= 10^4
 *   - 0 <= k < n
 *   - src != dst
 *
 * Target: O(k * e) time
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
public class CheapestFlightsWithinKStops {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        throw new UnsupportedOperationException("TODO");
    }
}
