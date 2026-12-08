package drill.p08_heap.s1_topk;

import java.util.*;
import drill.common.*;

/*
 * Kth Largest in a Stream  (Easy)
 * Pattern: Heaps  >  Size-k heap
 *
 * An object that starts with k elements worth of context and then add(val) returns the kth
 * largest so far. The heap lives on the object and never grows past k.
 *
 * CONTRACT
 * Constructor gets k and some starting values. add(val) inserts val and returns the kth
 * largest value seen so far. There are always at least k values when add returns.
 *
 * Target: O(log k) per add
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
public class KthLargestInStream {
    public KthLargestInStream(int k, int[] nums) {
        // TODO: initialise your fields
    }
    public int add(int val) {
        throw new UnsupportedOperationException("TODO");
    }
}
