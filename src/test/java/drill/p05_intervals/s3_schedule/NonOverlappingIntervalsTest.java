package drill.p05_intervals.s3_schedule;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class NonOverlappingIntervalsTest {
    @Test void example() { assertEquals(1, new NonOverlappingIntervals().eraseOverlapIntervals(new int[][] {{1, 2}, {2, 3}, {3, 4}, {1, 3}})); }
    @Test void duplicates() { assertEquals(2, new NonOverlappingIntervals().eraseOverlapIntervals(new int[][] {{1, 2}, {1, 2}, {1, 2}})); }
    @Test void touching() { assertEquals(0, new NonOverlappingIntervals().eraseOverlapIntervals(new int[][] {{1, 2}, {2, 3}})); }
    @Test void longEarlyBlocker() { assertEquals(2, new NonOverlappingIntervals().eraseOverlapIntervals(new int[][] {{1, 100}, {11, 22}, {1, 11}, {2, 12}})); }
}
