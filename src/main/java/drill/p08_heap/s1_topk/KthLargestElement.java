package drill.p08_heap.s1_topk;

import java.util.*;
import drill.common.*;

/*
 * Kth Largest Element in an Array  (Medium)
 * Pattern: Heaps  >  Size-k heap
 *
 * PROBLEM
 * Given an integer array nums and an integer k, return the kth largest element: the element
 * that would be at position k if you sorted nums in descending order. Duplicates count
 * separately.
 *
 * Do not sort the whole array.
 *
 * HINT
 * The kth largest in unsorted input, not the k largest distinct. A size-k min-heap, or
 * quickselect if you can write the partition cleanly. State both bounds.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  nums = {3, 2, 1, 5, 6, 4}, k = 2
 *     Output: 5
 *     Explanation: Sorted descending the array is 6, 5, 4, 3, 2, 1. The 2nd largest is
 *     5.
 *
 *   Example 2
 *     Input:  nums = {3, 2, 3, 1, 2, 4, 5, 5, 6}, k = 4
 *     Output: 4
 *
 * CONSTRAINTS
 *   - 1 <= k <= nums.length <= 10^5
 *   - -10^4 <= nums[i] <= 10^4
 *
 * Target: O(n log k) heap, or O(n) average quickselect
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
public class KthLargestElement {
    public int findKthLargest(int[] nums, int k) {
        throw new UnsupportedOperationException("TODO");
    }
}
