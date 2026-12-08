package drill.p07_monotonic.s2_hist;

import java.util.*;
import drill.common.*;

/*
 * Sum of Subarray Ranges  (Medium)
 * Pattern: Monotonic stack and deque  >  Histogram rectangle
 *
 * For every subarray add (max - min). That is sum of subarray maxes minus sum of subarray
 * mins. Two monotonic passes, opposite comparisons.
 *
 * CONTRACT
 * Return the sum of (max - min) over every contiguous subarray. Values may be negative.
 * O(n).
 *
 * Target: O(n) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * The histogram is circular. A sentinel at the end is the wrong close. Run the linear
 * algorithm on a conceptual 2n copy and only accept rectangles that do not wrap past n, or
 * the area will use the same bar twice.
 *   Which line of your code breaks?
 */
public class SumOfSubarrayRanges {
    public long subArrayRanges(int[] nums) {
        throw new UnsupportedOperationException("TODO");
    }
}
