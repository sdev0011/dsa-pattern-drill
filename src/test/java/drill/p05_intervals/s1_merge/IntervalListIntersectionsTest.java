package drill.p05_intervals.s1_merge;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class IntervalListIntersectionsTest {
    @Test void example() {
        assertArrayEquals(new int[][] {{1, 2}, {5, 5}, {8, 10}, {15, 23}, {24, 24}, {25, 25}},
            new IntervalListIntersections().intervalIntersection(new int[][] {{0, 2}, {5, 10}, {13, 23}, {24, 25}}, new int[][] {{1, 5}, {8, 12}, {15, 24}, {25, 26}}));
    }
    @Test void emptySide() { assertArrayEquals(new int[][] {}, new IntervalListIntersections().intervalIntersection(new int[][] {{1, 3}, {5, 9}}, new int[][] {})); }
    @Test void containment() { assertArrayEquals(new int[][] {{2, 3}, {5, 6}}, new IntervalListIntersections().intervalIntersection(new int[][] {{1, 10}}, new int[][] {{2, 3}, {5, 6}})); }
}
