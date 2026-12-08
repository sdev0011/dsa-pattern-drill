package drill.p05_intervals.s2_sweep;

import java.util.*;
import drill.common.*;

/*
 * Meeting Rooms II  (Medium)
 * Pattern: Intervals  >  Line sweep
 *
 * PROBLEM
 * Each meeting is a half-open interval [start, end): a room becomes free at the end time,
 * so [1, 5] and [5, 10] can use the same room.
 *
 * Return the minimum number of meeting rooms needed to host every meeting.
 *
 * HINT
 * Minimum rooms so every meeting is hosted. Touching endpoints share a room only if the
 * statement says the room frees at end. Match the tie-break to that sentence.
 *
 * New to this pattern? Read the README.md in this folder first.
 *
 * EXAMPLES
 *   Example 1
 *     Input:  intervals = {{0, 30}, {5, 10}, {15, 20}}
 *     Output: 2
 *     Explanation: [0, 30] overlaps both other meetings, but [5, 10] and [15, 20] do
 *     not overlap each other. Two rooms are enough.
 *
 *   Example 2
 *     Input:  intervals = {{7, 10}, {2, 4}}
 *     Output: 1
 *
 * CONSTRAINTS
 *   - 1 <= intervals.length <= 10^4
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
 * Each interval has a different weight and you need the covered length, not the depth.
 * Store +w and -w, and add depth * (time - prevTime) only when depth > 0.
 *   Which line of your code breaks?
 */
public class MeetingRoomsII {
    public int minMeetingRooms(int[][] intervals) {
        throw new UnsupportedOperationException("TODO");
    }
}
