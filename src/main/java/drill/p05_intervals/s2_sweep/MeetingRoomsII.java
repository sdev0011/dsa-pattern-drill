package drill.p05_intervals.s2_sweep;

import java.util.*;
import drill.common.*;

/*
 * Meeting Rooms II  (Medium)
 * Pattern: Intervals  >  Line sweep
 *
 * Minimum rooms so every meeting is hosted. Touching endpoints share a room only if the
 * statement says the room frees at end. Match the tie-break to that sentence.
 *
 * CONTRACT
 * Meetings are half-open [start, end): a room frees at end, so [1,5] and [5,10] can share a
 * room. Return the minimum number of rooms.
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
