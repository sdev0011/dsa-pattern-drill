package drill.p10_graphs.s4_short;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class MinimumObstacleRemovalTest {
    @Test void example() { assertEquals(2, new MinimumObstacleRemoval().minimumObstacles(new int[][] {{0, 1, 1}, {1, 1, 0}, {1, 1, 0}})); }
    @Test void freePath() { assertEquals(0, new MinimumObstacleRemoval().minimumObstacles(new int[][] {{0, 1, 0, 0, 0}, {0, 1, 0, 1, 0}, {0, 0, 0, 1, 0}})); }
    @Test void single() { assertEquals(0, new MinimumObstacleRemoval().minimumObstacles(new int[][] {{0}})); }
    @Test void longFreeDetourBeatsShortWall() { assertEquals(0, new MinimumObstacleRemoval().minimumObstacles(new int[][] {{0, 1, 0}, {0, 1, 0}, {0, 0, 0}})); }
}
