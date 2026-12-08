package drill.p10_graphs.s3_uf;

import java.util.*;
import drill.common.*;

/*
 * Earliest Moment Everyone Becomes Friends  (Medium)
 * Pattern: Graphs  >  Union-find
 *
 * PROBLEM
 * There are n people labelled 0 to n - 1. Each log {timestamp, x, y} says x and y became
 * friends at that time. Friendship is transitive: a friend of a friend is also in your
 * group. The logs may be unsorted.
 *
 * Return the earliest timestamp at which everyone is in a single group, or -1 if that never
 * happens.
 *
 * HINT
 * Friendship logs in time order. Union as time advances. The answer is the timestamp when
 * only one component remains. If the log ends with more than one component, return -1.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  logs = {{20190101, 0, 1}, {20190104, 3, 4}, {20190107, 2, 3}, {20190211, 1, 5}, {20190224, 2, 4}, {20190301, 0, 3}, {20190312, 1, 2}, {20190322, 4, 5}}, n = 6
 *     Output: 20190301
 *     Explanation: After the log at 20190301 joins 0 and 3, all six people are in one
 *     group.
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
