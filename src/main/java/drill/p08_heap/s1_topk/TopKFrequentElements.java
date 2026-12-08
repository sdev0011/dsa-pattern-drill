package drill.p08_heap.s1_topk;

import java.util.*;
import drill.common.*;

/*
 * Top K Frequent Elements  (Medium)
 * Pattern: Heaps  >  Size-k heap
 *
 * PROBLEM
 * Return the k most frequent values, in any order. The answer is unique.
 *
 * NOTE
 * Return the k most frequent values. Count, then a size-k heap. A bucket of lists indexed
 * by frequency is O(n) and worth saying out loud.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {1, 1, 1, 2, 2, 3}, k = 2
 *     Output: {1, 2}  (any order)
 *
 *   Example 2
 *     Input:  nums = {1}, k = 1
 *     Output: {1}  (any order)
 *
 * CONSTRAINTS
 *   - 1 <= nums.length <= 10^5
 *   - -10^4 <= nums[i] <= 10^4
 *   - 1 <= k <= number of distinct values
 *   - the answer is unique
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
public class TopKFrequentElements {
    public int[] topKFrequent(int[] nums, int k) {
        throw new UnsupportedOperationException("TODO");
    }
}
