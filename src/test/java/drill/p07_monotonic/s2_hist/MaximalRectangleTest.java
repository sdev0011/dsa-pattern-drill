package drill.p07_monotonic.s2_hist;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class MaximalRectangleTest {
    private static char[][] grid(String... rows) { char[][] g = new char[rows.length][]; for (int i = 0; i < rows.length; i++) g[i] = rows[i].toCharArray(); return g; }
    @Test void example() { assertEquals(6, new MaximalRectangle().maximalRectangle(grid("10100", "10111", "11111", "10010"))); }
    @Test void zero() { assertEquals(0, new MaximalRectangle().maximalRectangle(grid("0"))); }
    @Test void one() { assertEquals(1, new MaximalRectangle().maximalRectangle(grid("1"))); }
    @Test void column() { assertEquals(3, new MaximalRectangle().maximalRectangle(grid("1", "1", "1"))); }
}
