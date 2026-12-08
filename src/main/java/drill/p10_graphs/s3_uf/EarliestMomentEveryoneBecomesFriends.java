package drill.p10_graphs.s3_uf;

import java.util.*;
import drill.common.*;

/*
 * Earliest Moment Everyone Becomes Friends  (Medium)
 * Pattern: Graphs  >  Union-find
 *
 * PROBLEM
 * People 0..n-1. logs[i] = {timestamp, x, y}: x and y become friends then. Logs may be
 * unsorted; timestamps are distinct. Friendship is transitive. Return the earliest time
 * everyone is connected, or -1.
 *
 * NOTE
 * Friendship logs in time order. Union as time advances. The answer is the timestamp when
 * only one component remains. If the log ends with more than one component, return -1.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  logs = {{20190101, 0, 1}, {20190104, 3, 4}, {20190107, 2, 3}, {20190211, 1, 5}, {20190224, 2, 4}, {20190301, 0, 3}, {20190312, 1, 2}, {20190322, 4, 5}}, n = 6
 *     Output: 20190301
 *
 *   Example 2
 *     Input:  logs = {{0, 2, 0}, {1, 0, 1}, {3, 0, 3}, {4, 1, 2}, {7, 3, 1}}, n = 4
 *     Output: 3
 *
 * CONSTRAINTS
 *   - 2 <= n <= 100
 *   - 1 <= logs.length <= 10^4
 *   - 0 <= timestamp <= 10^9, all distinct
 *   - 0 <= x, y < n, x != y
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
