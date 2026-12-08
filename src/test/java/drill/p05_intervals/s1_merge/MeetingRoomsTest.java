package drill.p05_intervals.s1_merge;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class MeetingRoomsTest {
    @Test void clash() { assertFalse(new MeetingRooms().canAttendMeetings(new int[][] {{0, 30}, {5, 10}, {15, 20}})); }
    @Test void fine() { assertTrue(new MeetingRooms().canAttendMeetings(new int[][] {{7, 10}, {2, 4}})); }
    @Test void touching() { assertTrue(new MeetingRooms().canAttendMeetings(new int[][] {{1, 5}, {5, 8}})); }
    @Test void none() { assertTrue(new MeetingRooms().canAttendMeetings(new int[][] {})); }
}
