package drill.p08_heap.s2_median;

import java.util.*;
import drill.common.*;

/*
 * Find Median from Data Stream  (Hard)
 * Pattern: Heaps  >  Two heaps
 *
 * PROBLEM
 * Design a class that receives numbers one at a time. addNum(x) adds a number, and
 * findMedian() returns the median of everything added so far.
 *
 * The median is the middle value of the sorted numbers. If there is an even count, it is
 * the average of the two middle values. Numbers span the whole int range, so do not add two
 * ints before converting to double.
 *
 * HINT
 * addNum and findMedian. The two-heap invariant above. Do not sort on each query.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     addNum(1)
 *     addNum(2)
 *     findMedian() -> 1.5
 *     addNum(3)
 *     findMedian() -> 2.0
 *     Explanation: With 1 and 2 the median is (1 + 2) / 2 = 1.5. After adding 3 it is
 *     the middle value, 2.
 *
 * CONSTRAINTS
 *   - -2^31 <= x <= 2^31 - 1
 *   - findMedian is called only after at least one addNum
 *   - at most 5 * 10^4 calls in total
 *
 * Target: O(log n) add, O(1) median
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * The window slides and you must delete an arbitrary value, not the top. Lazy-delete: a map
 * of pending removals, and pop a top only when it is pending.
 *   Which line of your code breaks?
 */
public class FindMedianFromDataStream {
    public void addNum(int x) {
        throw new UnsupportedOperationException("TODO");
    }
    public double findMedian() {
        throw new UnsupportedOperationException("TODO");
    }
}
