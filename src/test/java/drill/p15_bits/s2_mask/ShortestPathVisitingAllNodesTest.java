package drill.p15_bits.s2_mask;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class ShortestPathVisitingAllNodesTest {
    @Test void star() { assertEquals(4, new ShortestPathVisitingAllNodes().shortestPathLength(new int[][] {{1, 2, 3}, {0}, {0}, {0}})); }
    @Test void example() { assertEquals(4, new ShortestPathVisitingAllNodes().shortestPathLength(new int[][] {{1}, {0, 2, 4}, {1, 3, 4}, {2}, {1, 2}})); }
    @Test void single() { assertEquals(0, new ShortestPathVisitingAllNodes().shortestPathLength(new int[][] {{}})); }
    @Test void edge() { assertEquals(1, new ShortestPathVisitingAllNodes().shortestPathLength(new int[][] {{1}, {0}})); }
}
