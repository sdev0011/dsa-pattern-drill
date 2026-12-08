package drill.p08_heap.s3_kway;

import java.util.*;
import drill.common.*;

/*
 * Kth Smallest Element in a Sorted Matrix  (Medium)
 * Pattern: Heaps  >  K-way merge
 *
 * PROBLEM
 * n x n matrix; every row and every column is sorted ascending. Return the kth smallest
 * value (1-based, counting duplicates).
 *
 * NOTE
 * Rows and columns are each sorted. The matrix is not fully sorted. K-way merge of the
 * rows, stop at k. Binary search on the value is the other valid answer; know which
 * constraints favor which.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  matrix = {{1, 5, 9}, {10, 11, 13}, {12, 13, 15}}, k = 8
 *     Output: 13
 *
 *   Example 2
 *     Input:  matrix = {{-5}}, k = 1
 *     Output: -5
 *
 * CONSTRAINTS
 *   - 1 <= n <= 300
 *   - -10^9 <= matrix[i][j] <= 10^9
 *   - 1 <= k <= n^2
 *
 * Target: O(k log n) heap, or O(n log(max-min) * log n) search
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
public class KthSmallestInSortedMatrix {
    public int kthSmallest(int[][] matrix, int k) {
        throw new UnsupportedOperationException("TODO");
    }
}
