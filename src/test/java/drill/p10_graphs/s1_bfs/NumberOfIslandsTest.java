package drill.p10_graphs.s1_bfs;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class NumberOfIslandsTest {
    private static char[][] grid(String... rows) { char[][] g = new char[rows.length][]; for (int i = 0; i < rows.length; i++) g[i] = rows[i].toCharArray(); return g; }
    @Test void one() { assertEquals(1, new NumberOfIslands().numIslands(grid("11110", "11010", "11000", "00000"))); }
    @Test void three() { assertEquals(3, new NumberOfIslands().numIslands(grid("11000", "11000", "00100", "00011"))); }
    @Test void water() { assertEquals(0, new NumberOfIslands().numIslands(grid("0"))); }
    @Test void diagonalDoesNotConnect() { assertEquals(5, new NumberOfIslands().numIslands(grid("101", "010", "101"))); }
}
