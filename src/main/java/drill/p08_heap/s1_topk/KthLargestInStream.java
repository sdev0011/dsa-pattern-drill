package drill.p08_heap.s1_topk;

import java.util.*;
import drill.common.*;

/*
 * Kth Largest in a Stream  (Easy)
 * Pattern: Heaps  >  Size-k heap
 *
 * PROBLEM
 * Design a class that tracks the kth largest value in a stream.
 *
 * KthLargestInStream(k, nums) starts with k and some initial values. add(val) adds val to
 * the stream and returns the kth largest value seen so far (counting duplicates). Whenever
 * add returns, at least k values have been seen.
 *
 * HINT
 * An object that starts with k elements worth of context and then add(val) returns the kth
 * largest so far. The heap lives on the object and never grows past k.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     new KthLargestInStream(3, {4, 5, 8, 2})
 *     add(3)  -> 4
 *     add(5)  -> 5
 *     add(10) -> 5
 *     add(9)  -> 8
 *     add(4)  -> 8
 *     Explanation: After adding 3 the values are 2, 3, 4, 5, 8, and the 3rd largest is
 *     4. After adding 10 the top three are 10, 8, 5, so the answer is 5.
 *
 * CONSTRAINTS
 *   - 1 <= k <= 10^4
 *   - 0 <= nums.length <= 10^4
 *   - -10^4 <= nums[i], val <= 10^4
 *   - at most 10^4 calls to add
 *   - at least k values exist whenever add returns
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
