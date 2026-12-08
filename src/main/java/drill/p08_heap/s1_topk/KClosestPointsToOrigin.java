package drill.p08_heap.s1_topk;

import java.util.*;
import drill.common.*;

/*
 * K Closest Points to Origin  (Medium)
 * Pattern: Heaps  >  Size-k heap
 *
 * k points with smallest Euclidean distance. Compare squared distance so you do not sqrt.
 * Size-k heap, evict the farthest.
 *
 * CONTRACT
 * Return the k points closest to (0, 0) by Euclidean distance, in any order. The answer is
 * unique. Compare squared distances; do not call sqrt.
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
