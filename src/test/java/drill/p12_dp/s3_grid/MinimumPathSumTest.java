package drill.p12_dp.s3_grid;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class MinimumPathSumTest {
    @Test void example() { assertEquals(7, new MinimumPathSum().minPathSum(new int[][] {{1, 3, 1}, {1, 5, 1}, {4, 2, 1}})); }
    @Test void wide() { assertEquals(12, new MinimumPathSum().minPathSum(new int[][] {{1, 2, 3}, {4, 5, 6}})); }
    @Test void single() { assertEquals(5, new MinimumPathSum().minPathSum(new int[][] {{5}})); }
    @Test void column() { assertEquals(6, new MinimumPathSum().minPathSum(new int[][] {{1}, {2}, {3}})); }
}
