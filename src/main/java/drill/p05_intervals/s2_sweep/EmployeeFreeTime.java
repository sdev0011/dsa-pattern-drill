package drill.p05_intervals.s2_sweep;

import java.util.*;
import drill.common.*;

/*
 * Employee Free Time  (Hard)
 * Pattern: Intervals  >  Line sweep
 *
 * PROBLEM
 * schedule.get(e) holds employee e's busy intervals {start, end}, sorted and non-
 * overlapping.
 *
 * Return every finite interval of positive length during which no employee is busy, sorted
 * by start. Ignore the unbounded time before everyone's first meeting and after the last
 * one. [1, 3] followed by [3, 4] leaves no gap.
 *
 * HINT
 * Each employee has sorted busy intervals. The common free time is every gap where the
 * sweep depth is zero, excluding the unbounded ends.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  schedule = [[[1, 2], [5, 6]], [[1, 3]], [[4, 10]]]
 *     Output: [[3, 4]]
 *     Explanation: Someone is busy from 1 to 3, and from 4 to 10. The only time nobody
 *     is busy is 3 to 4.
 *
 *   Example 2
 *     Input:  schedule = [[[1, 3], [6, 7]], [[2, 4]], [[2, 5], [9, 12]]]
 *     Output: [[5, 6], [7, 9]]
 *
 * CONSTRAINTS
 *   - 1 <= schedule.size() <= 50
 *   - 1 <= schedule.get(e).size() <= 50
 *   - 0 <= start < end <= 10^8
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
