package drill.p05_intervals.s1_merge;

import java.util.*;
import drill.common.*;

/*
 * Meeting Rooms  (Easy)
 * Pattern: Intervals  >  Sort by start and merge
 *
 * PROBLEM
 * Each meeting is a half-open interval [start, end): a meeting that ends at 10 and another
 * that starts at 10 do not clash.
 *
 * Given all the meetings, return true if one person can attend every one of them.
 *
 * HINT
 * Can one person attend every meeting? After sorting by start, any overlap of a meeting
 * with the previous end is a no.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  intervals = {{0, 30}, {5, 10}, {15, 20}}
 *     Output: false
 *     Explanation: [0, 30] clashes with both [5, 10] and [15, 20].
 *
 *   Example 2
 *     Input:  intervals = {{7, 10}, {2, 4}}
 *     Output: true
 *
 * CONSTRAINTS
 *   - 0 <= intervals.length <= 10^4
 *   - 0 <= start < end <= 10^6
 *
 * Target: O(n log n) time
 *
 * BEFORE YOU TYPE (write these three lines first)
 *   Pattern / subpattern:
 *   Invariant:
 *   Complexity the constraint forces:
 *
 * AFTER THE TESTS PASS: mutation
 * You need the maximum number of intervals stacked at one time. Merging throws that
 * information away. Switch to a sweep.
 *   Which line of your code breaks?
 */
public class MeetingRooms {
    public boolean canAttendMeetings(int[][] intervals) {
        throw new UnsupportedOperationException("TODO");
    }
}
