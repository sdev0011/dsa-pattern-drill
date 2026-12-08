package drill.p08_heap.s1_topk;

import java.util.*;
import drill.common.*;

/*
 * K Closest Points to Origin  (Medium)
 * Pattern: Heaps  >  Size-k heap
 *
 * PROBLEM
 * Given points on a plane as {x, y} and an integer k, return the k points closest to the
 * origin (0, 0), in any order. Distance is the usual straight-line distance. The answer is
 * unique.
 *
 * Compare squared distances (x*x + y*y) so you never need a square root.
 *
 * HINT
 * k points with smallest Euclidean distance. Compare squared distance so you do not sqrt.
 * Size-k heap, evict the farthest.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  points = {{1, 3}, {-2, 2}}, k = 1
 *     Output: {{-2, 2}}
 *     Explanation: (1,3) has squared distance 10, and (-2,2) has 8, so (-2,2) is
 *     closer.
 *
 *   Example 2
 *     Input:  points = {{3, 3}, {5, -1}, {-2, 4}}, k = 2
 *     Output: {{3, 3}, {-2, 4}}  (any order)
 *
 * CONSTRAINTS
 *   - 1 <= k <= points.length <= 10^4
 *   - -10^4 <= x, y <= 10^4
 *
 * Target: O(n log k) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * k = n, or you need the elements in fully sorted order of all n. The heap bound becomes n
 * log n, same as sorting, so just sort.
 *   Which line of your code breaks?
 */
public class KClosestPointsToOrigin {
    public int[][] kClosest(int[][] points, int k) {
        throw new UnsupportedOperationException("TODO");
    }
}
