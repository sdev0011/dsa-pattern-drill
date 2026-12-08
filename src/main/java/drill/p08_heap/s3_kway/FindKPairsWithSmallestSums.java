package drill.p08_heap.s3_kway;

import java.util.*;
import drill.common.*;

/*
 * Find K Pairs with Smallest Sums  (Medium)
 * Pattern: Heaps  >  K-way merge
 *
 * PROBLEM
 * You are given two arrays a and b, both sorted in ascending order, and an integer k. A
 * pair takes one value from a and one from b.
 *
 * Return the k pairs with the smallest sums, in any order. If there are fewer than k pairs,
 * return them all. Do not build all a.length * b.length pairs.
 *
 * HINT
 * Two sorted arrays. The k pairs (one from each) with the smallest sums. Heap starts at
 * (0,0) and pushes the two neighbors. Do not enumerate n*m.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  a = {1, 7, 11}, b = {2, 4, 6}, k = 3
 *     Output: [{1, 2}, {1, 4}, {1, 6}]  (any order)
 *     Explanation: The three smallest sums are 1+2 = 3, 1+4 = 5 and 1+6 = 7. The next
 *     would be 7+2 = 9.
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
