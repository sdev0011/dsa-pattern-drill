package drill.p05_intervals.s2_sweep;

import java.util.*;
import drill.common.*;

/*
 * My Calendar III  (Hard)
 * Pattern: Intervals  >  Line sweep
 *
 * After each added interval, return the maximum k such that some point is covered k times.
 * n is a few hundred: resweeping is acceptable. A segment tree is the follow-up, not the
 * first answer.
 *
 * CONTRACT
 * book(start, end) adds the half-open interval [start, end) and returns the largest k such
 * that some point is now covered by k booked intervals. At most a few hundred calls: re-
 * sweeping is acceptable.
 *
 * Target: O(n^2) acceptable at the stated n
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * Each interval has a different weight and you need the covered length, not the depth.
 * Store +w and -w, and add depth * (time - prevTime) only when depth > 0.
 *   Which line of your code breaks?
 */
public class MyCalendarIII {
    public int book(int start, int end) {
        throw new UnsupportedOperationException("TODO");
    }
}
