package drill.p05_intervals.s3_schedule;

import java.util.*;
import drill.common.*;

/*
 * Maximum Length of Pair Chain  (Medium)
 * Pattern: Intervals  >  Schedule by earliest end
 *
 * Pairs (a, b) with a < b. A chain needs b < next a, a strict gap. Sort by b. This is
 * activity selection with a stricter join.
 *
 * CONTRACT
 * pairs[i] = {a, b} with a < b. Pair (c, d) can follow (a, b) only if b < c (strict). Pairs
 * may be used in any order. Return the longest chain length.
 *
 * Target: O(n log n) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * Each taken interval produces a value, not a count of 1. Earliest-end is no longer
 * optimal. That is weighted interval scheduling: sort by end, binary search the previous
 * compatible, then DP.
 *   Which line of your code breaks?
 */
public class MaximumLengthOfPairChain {
    public int findLongestChain(int[][] pairs) {
        throw new UnsupportedOperationException("TODO");
    }
}
