package drill.p10_graphs.s4_short;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class PathWithMinimumEffortTest {
    @Test void example() { assertEquals(2, new PathWithMinimumEffort().minimumEffortPath(new int[][] {{1, 2, 2}, {3, 8, 2}, {5, 3, 5}})); }
    @Test void second() { assertEquals(1, new PathWithMinimumEffort().minimumEffortPath(new int[][] {{1, 2, 3}, {3, 8, 4}, {5, 3, 5}})); }
    @Test void flatRoute() { assertEquals(0, new PathWithMinimumEffort().minimumEffortPath(new int[][] {{1, 2, 1, 1, 1}, {1, 2, 1, 2, 1}, {1, 2, 1, 2, 1}, {1, 2, 1, 2, 1}, {1, 1, 1, 2, 1}})); }
    @Test void single() { assertEquals(0, new PathWithMinimumEffort().minimumEffortPath(new int[][] {{5}})); }
}
