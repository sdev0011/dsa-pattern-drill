package drill.p10_graphs.s1_bfs;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class RottingOrangesTest {
    @Test void example() { assertEquals(4, new RottingOranges().orangesRotting(new int[][] {{2, 1, 1}, {1, 1, 0}, {0, 1, 1}})); }
    @Test void isolated() { assertEquals(-1, new RottingOranges().orangesRotting(new int[][] {{2, 1, 1}, {0, 1, 1}, {1, 0, 1}})); }
    @Test void noFresh() { assertEquals(0, new RottingOranges().orangesRotting(new int[][] {{0, 2}})); }
    @Test void freshWithoutRotten() { assertEquals(-1, new RottingOranges().orangesRotting(new int[][] {{1}})); }
    @Test void twoSources() { assertEquals(1, new RottingOranges().orangesRotting(new int[][] {{2, 1, 2}})); }
}
