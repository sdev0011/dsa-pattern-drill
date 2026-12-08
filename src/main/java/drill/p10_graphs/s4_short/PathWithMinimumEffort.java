package drill.p10_graphs.s4_short;

import java.util.*;
import drill.common.*;

/*
 * Path With Minimum Effort  (Medium)
 * Pattern: Graphs  >  Weighted shortest path
 *
 * Grid, move 4 ways. Effort of a path is the maximum absolute height difference along it.
 * Minimize that effort. Same heap, but the relaxation is max(soFar, |h[u]-h[v]|), not a
 * sum.
 *
 * CONTRACT
 * Move 4 ways from top-left to bottom-right. A path's effort is the maximum |height
 * difference| between consecutive cells on it. Return the minimum effort.
 *
 * Target: O(nm log (nm)) time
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
public class PathWithMinimumEffort {
    public int minimumEffortPath(int[][] heights) {
        throw new UnsupportedOperationException("TODO");
    }
}
