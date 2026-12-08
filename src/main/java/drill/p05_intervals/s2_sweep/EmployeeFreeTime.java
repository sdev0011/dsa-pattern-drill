package drill.p05_intervals.s2_sweep;

import java.util.*;
import drill.common.*;

/*
 * Employee Free Time  (Hard)
 * Pattern: Intervals  >  Line sweep
 *
 * Each employee has sorted busy intervals. The common free time is every gap where the
 * sweep depth is zero, excluding the unbounded ends.
 *
 * CONTRACT
 * schedule.get(e) is employee e's busy intervals {start, end}, sorted and disjoint. Return
 * every finite gap of positive length when nobody is busy, sorted. [1,3] and [3,4] leave no
 * gap.
 *
 * Target: O(n log n) time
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
public class EmployeeFreeTime {
    public List<int[]> employeeFreeTime(List<List<int[]>> schedule) {
        throw new UnsupportedOperationException("TODO");
    }
}
