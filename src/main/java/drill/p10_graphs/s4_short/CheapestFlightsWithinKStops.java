package drill.p10_graphs.s4_short;

import java.util.*;
import drill.common.*;

/*
 * Cheapest Flights Within K Stops  (Medium)
 * Pattern: Graphs  >  Weighted shortest path
 *
 * At most k stops. Plain Dijkstra can return a cheaper path that uses too many flights.
 * Relax all edges k + 1 rounds from a cloned distance array, or put stops-used in the
 * state.
 *
 * CONTRACT
 * flights[i] = {from, to, price}. Return the cheapest price from src to dst using at most k
 * stops (k + 1 flights), or -1.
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
