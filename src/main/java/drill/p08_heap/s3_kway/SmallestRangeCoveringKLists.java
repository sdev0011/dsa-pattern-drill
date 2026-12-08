package drill.p08_heap.s3_kway;

import java.util.*;
import drill.common.*;

/*
 * Smallest Range Covering K Lists  (Hard)
 * Pattern: Heaps  >  K-way merge
 *
 * Each list is sorted. Pick a window [L, R] that contains at least one value from every
 * list, minimize R - L. K-way merge while a counter tracks how many lists are present;
 * shrink the left side of the included prefix.
 *
 * CONTRACT
 * Each list is sorted ascending. Return {a, b}, the smallest range containing at least one
 * value from every list. Smaller means smaller b - a; on a tie, smaller a.
 *
 * Target: O(n log k) time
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
public class SmallestRangeCoveringKLists {
    public int[] smallestRange(List<List<Integer>> nums) {
        throw new UnsupportedOperationException("TODO");
    }
}
