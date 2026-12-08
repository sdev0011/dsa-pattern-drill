package drill.p05_intervals.s2_sweep;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class DivideIntervalsIntoMinimumGroupsTest {
    @Test void example() { assertEquals(3, new DivideIntervalsIntoMinimumGroups().minGroups(new int[][] {{5, 10}, {6, 8}, {1, 5}, {2, 3}, {1, 10}})); }
    @Test void disjoint() { assertEquals(1, new DivideIntervalsIntoMinimumGroups().minGroups(new int[][] {{1, 3}, {5, 6}, {8, 10}, {11, 13}})); }
    @Test void touchConflicts() { assertEquals(2, new DivideIntervalsIntoMinimumGroups().minGroups(new int[][] {{1, 5}, {5, 8}})); }
    @Test void pointIntervals() { assertEquals(2, new DivideIntervalsIntoMinimumGroups().minGroups(new int[][] {{3, 3}, {3, 3}})); }
}
