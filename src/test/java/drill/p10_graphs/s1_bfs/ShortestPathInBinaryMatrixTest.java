package drill.p10_graphs.s1_bfs;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class ShortestPathInBinaryMatrixTest {
    @Test void diagonal() { assertEquals(2, new ShortestPathInBinaryMatrix().shortestPathBinaryMatrix(new int[][] {{0, 1}, {1, 0}})); }
    @Test void example() { assertEquals(4, new ShortestPathInBinaryMatrix().shortestPathBinaryMatrix(new int[][] {{0, 0, 0}, {1, 1, 0}, {1, 1, 0}})); }
    @Test void blockedStart() { assertEquals(-1, new ShortestPathInBinaryMatrix().shortestPathBinaryMatrix(new int[][] {{1, 0, 0}, {1, 1, 0}, {1, 1, 0}})); }
    @Test void single() { assertEquals(1, new ShortestPathInBinaryMatrix().shortestPathBinaryMatrix(new int[][] {{0}})); }
    @Test void walledOff() { assertEquals(-1, new ShortestPathInBinaryMatrix().shortestPathBinaryMatrix(new int[][] {{0, 0, 0}, {1, 1, 1}, {0, 0, 0}})); }
}
