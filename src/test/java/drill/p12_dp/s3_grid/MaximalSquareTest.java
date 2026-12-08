package drill.p12_dp.s3_grid;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class MaximalSquareTest {
    private static char[][] grid(String... rows) { char[][] g = new char[rows.length][]; for (int i = 0; i < rows.length; i++) g[i] = rows[i].toCharArray(); return g; }
    @Test void example() { assertEquals(4, new MaximalSquare().maximalSquare(grid("10100", "10111", "11111", "10010"))); }
    @Test void diagonal() { assertEquals(1, new MaximalSquare().maximalSquare(grid("01", "10"))); }
    @Test void zero() { assertEquals(0, new MaximalSquare().maximalSquare(grid("0"))); }
    @Test void full() { assertEquals(9, new MaximalSquare().maximalSquare(grid("111", "111", "111"))); }
}
