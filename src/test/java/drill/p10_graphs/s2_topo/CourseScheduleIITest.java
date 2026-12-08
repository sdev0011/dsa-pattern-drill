package drill.p10_graphs.s2_topo;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class CourseScheduleIITest {
    private static void assertValid(int n, int[][] pre, int[] order) {
        assertEquals(n, order.length, "order must list every course once");
        int[] pos = new int[n]; Arrays.fill(pos, -1);
        for (int i = 0; i < n; i++) { assertEquals(-1, pos[order[i]], "course repeated"); pos[order[i]] = i; }
        for (int[] p : pre) assertTrue(pos[p[1]] < pos[p[0]], "prereq " + p[1] + " must come before " + p[0]);
    }
    @Test void simple() { int[][] p = {{1, 0}}; assertValid(2, p, new CourseScheduleII().findOrder(2, p)); }
    @Test void diamond() { int[][] p = {{1, 0}, {2, 0}, {3, 1}, {3, 2}}; assertValid(4, p, new CourseScheduleII().findOrder(4, p)); }
    @Test void single() { assertArrayEquals(new int[] {0}, new CourseScheduleII().findOrder(1, new int[][] {})); }
    @Test void cycle() { assertEquals(0, new CourseScheduleII().findOrder(2, new int[][] {{0, 1}, {1, 0}}).length); }
}
