package drill.p10_graphs.s2_topo;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class ParallelCoursesTest {
    @Test void example() { assertEquals(2, new ParallelCourses().minimumSemesters(3, new int[][] {{1, 3}, {2, 3}})); }
    @Test void cycle() { assertEquals(-1, new ParallelCourses().minimumSemesters(3, new int[][] {{1, 2}, {2, 3}, {3, 1}})); }
    @Test void independent() { assertEquals(1, new ParallelCourses().minimumSemesters(4, new int[][] {})); }
    @Test void chain() { assertEquals(4, new ParallelCourses().minimumSemesters(4, new int[][] {{1, 2}, {2, 3}, {3, 4}})); }
}
