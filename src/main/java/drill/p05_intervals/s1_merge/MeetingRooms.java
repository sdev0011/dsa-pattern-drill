package drill.p05_intervals.s1_merge;

import java.util.*;
import drill.common.*;

/*
 * Meeting Rooms  (Easy)
 * Pattern: Intervals  >  Sort by start and merge
 *
 * PROBLEM
 * Meetings are half-open [start, end): one ending at 10 and one starting at 10 do not
 * clash. Return true if one person can attend every meeting.
 *
 * NOTE
 * Can one person attend every meeting? After sorting by start, any overlap of a meeting
 * with the previous end is a no.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  intervals = {{0, 30}, {5, 10}, {15, 20}}
 *     Output: false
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
