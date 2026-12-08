package drill.p15_bits.s2_mask;

import java.util.*;
import drill.common.*;

/*
 * Subsets, bitmask build  (Medium)
 * Pattern: Bits  >  Bitmasks
 *
 * Build all subsets by iterating masks, as a second implementation next to the recursive
 * one. The order will differ. The set of answers will not.
 *
 * CONTRACT
 * Values are distinct (n <= 20). Return every subset by iterating masks 0 .. 2^n - 1, not
 * by recursion.
 *
 * Target: O(n * 2^n) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * n is 40. A mask of visited items is impossible. Say the bound and look for a different
 * state (meet in the middle splits 40 into two 20s).
 *   Which line of your code breaks?
 */
public class SubsetsBitmask {
    public List<List<Integer>> subsets(int[] nums) {
        throw new UnsupportedOperationException("TODO");
    }
}
