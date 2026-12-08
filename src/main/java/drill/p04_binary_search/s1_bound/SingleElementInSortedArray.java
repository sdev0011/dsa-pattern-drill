package drill.p04_binary_search.s1_bound;

import java.util.*;
import drill.common.*;

/*
 * Single Element in a Sorted Array  (Medium)
 * Pattern: Binary search  >  Boundary on an index
 *
 * Every value appears twice except one. Pairs start at even indexes before the single
 * element and at odd indexes after it. The predicate is whether the pair alignment is
 * already broken.
 *
 * CONTRACT
 * Sorted array where every value appears exactly twice except one. Return that value in
 * O(log n).
 *
 * Target: O(log n) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * Equals are allowed on both sides of a rotation, so a[mid] == a[hi] no longer tells you
 * which half is sorted. That is the rotated subpattern, not this one.
 *   Which line of your code breaks?
 */
public class SingleElementInSortedArray {
    public int singleNonDuplicate(int[] nums) {
        throw new UnsupportedOperationException("TODO");
    }
}
