package drill.p10_graphs.s4_short;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class NetworkDelayTimeTest {
    @Test void example() { assertEquals(2, new NetworkDelayTime().networkDelayTime(new int[][] {{2, 1, 1}, {2, 3, 1}, {3, 4, 1}}, 4, 2)); }
    @Test void oneEdge() { assertEquals(1, new NetworkDelayTime().networkDelayTime(new int[][] {{1, 2, 1}}, 2, 1)); }
    @Test void unreachable() { assertEquals(-1, new NetworkDelayTime().networkDelayTime(new int[][] {{1, 2, 1}}, 2, 2)); }
    @Test void indirectIsFaster() { assertEquals(3, new NetworkDelayTime().networkDelayTime(new int[][] {{1, 2, 10}, {1, 3, 1}, {3, 2, 2}}, 3, 1)); }
}
