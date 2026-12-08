package drill.p10_graphs.s3_uf;

import java.util.*;
import drill.common.*;

/*
 * Earliest Moment Everyone Becomes Friends  (Medium)
 * Pattern: Graphs  >  Union-find
 *
 * Friendship logs in time order. Union as time advances. The answer is the timestamp when
 * only one component remains. If the log ends with more than one component, return -1.
 *
 * CONTRACT
 * People 0..n-1. logs[i] = {timestamp, x, y}: x and y become friends then. Logs may be
 * unsorted; timestamps are distinct. Friendship is transitive. Return the earliest time
 * everyone is connected, or -1.
 *
 * Target: O(n log n) to sort logs
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * You need the actual shortest path or the list of edges in a component's spanning tree in
 * order. Union-find drops path information. BFS or Kruskal with an edge list is the
 * replacement.
 *   Which line of your code breaks?
 */
public class EarliestMomentEveryoneBecomesFriends {
    public int earliestAcq(int[][] logs, int n) {
        throw new UnsupportedOperationException("TODO");
    }
}
