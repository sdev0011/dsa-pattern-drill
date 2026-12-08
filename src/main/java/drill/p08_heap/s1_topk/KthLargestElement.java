package drill.p08_heap.s1_topk;

import java.util.*;
import drill.common.*;

/*
 * Kth Largest Element in an Array  (Medium)
 * Pattern: Heaps  >  Size-k heap
 *
 * The kth largest in unsorted input, not the k largest distinct. A size-k min-heap, or
 * quickselect if you can write the partition cleanly. State both bounds.
 *
 * CONTRACT
 * Return the kth largest element in sorted order (not the kth distinct). Do not fully sort.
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
