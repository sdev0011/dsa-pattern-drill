package drill.p05_intervals.s2_sweep;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class MeetingRoomsIITest {
    @Test void example() { assertEquals(2, new MeetingRoomsII().minMeetingRooms(new int[][] {{0, 30}, {5, 10}, {15, 20}})); }
    @Test void disjoint() { assertEquals(1, new MeetingRoomsII().minMeetingRooms(new int[][] {{7, 10}, {2, 4}})); }
    @Test void touchingShares() { assertEquals(1, new MeetingRoomsII().minMeetingRooms(new int[][] {{1, 5}, {5, 10}})); }
    @Test void nested() { assertEquals(3, new MeetingRoomsII().minMeetingRooms(new int[][] {{1, 10}, {2, 9}, {3, 8}})); }
}
