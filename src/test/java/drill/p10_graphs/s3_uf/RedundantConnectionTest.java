package drill.p10_graphs.s3_uf;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class RedundantConnectionTest {
    @Test void triangle() { assertArrayEquals(new int[] {2, 3}, new RedundantConnection().findRedundantConnection(new int[][] {{1, 2}, {1, 3}, {2, 3}})); }
    @Test void square() { assertArrayEquals(new int[] {1, 4}, new RedundantConnection().findRedundantConnection(new int[][] {{1, 2}, {2, 3}, {3, 4}, {1, 4}, {1, 5}})); }
    @Test void cycleClosesLate() { assertArrayEquals(new int[] {4, 1}, new RedundantConnection().findRedundantConnection(new int[][] {{1, 2}, {2, 3}, {3, 4}, {4, 1}})); }
}
