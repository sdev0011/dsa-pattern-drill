package drill.p10_graphs.s2_topo;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class CourseScheduleTest {
    @Test void simple() { assertTrue(new CourseSchedule().canFinish(2, new int[][] {{1, 0}})); }
    @Test void twoCycle() { assertFalse(new CourseSchedule().canFinish(2, new int[][] {{1, 0}, {0, 1}})); }
    @Test void noPrereqs() { assertTrue(new CourseSchedule().canFinish(3, new int[][] {})); }
    @Test void threeCycle() { assertFalse(new CourseSchedule().canFinish(3, new int[][] {{0, 1}, {1, 2}, {2, 0}})); }
    @Test void selfLoop() { assertFalse(new CourseSchedule().canFinish(1, new int[][] {{0, 0}})); }
}
