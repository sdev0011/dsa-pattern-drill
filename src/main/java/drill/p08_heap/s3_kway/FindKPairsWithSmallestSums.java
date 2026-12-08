package drill.p08_heap.s3_kway;

import java.util.*;
import drill.common.*;

/*
 * Find K Pairs with Smallest Sums  (Medium)
 * Pattern: Heaps  >  K-way merge
 *
 * PROBLEM
 * a and b are sorted ascending. Return the k pairs [a[i], b[j]] with the smallest sums, in
 * any order (all pairs if there are fewer than k). Do not enumerate all n * m pairs.
 *
 * NOTE
 * Two sorted arrays. The k pairs (one from each) with the smallest sums. Heap starts at
 * (0,0) and pushes the two neighbors. Do not enumerate n*m.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  a = {1, 7, 11}, b = {2, 4, 6}, k = 3
 *     Output: [{1, 2}, {1, 4}, {1, 6}]  (any order)
 *
 *   Example 2
 *     Input:  a = {1, 1, 2}, b = {1, 2, 3}, k = 2
 *     Output: [{1, 1}, {1, 1}]  (any order)
 *
 * CONSTRAINTS
 *   - 1 <= a.length, b.length <= 10^5
 *   - -10^9 <= a[i], b[j] <= 10^9
 *   - 1 <= k <= 10^4 (k may exceed the number of pairs)
 *
 * Target: O(k log k) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * The lists are not sorted. A heap does not fix that. Sort each list first and say the
 * extra cost.
 *   Which line of your code breaks?
 */
public class FindKPairsWithSmallestSums {
    public List<List<Integer>> kSmallestPairs(int[] a, int[] b, int k) {
        throw new UnsupportedOperationException("TODO");
    }
}
