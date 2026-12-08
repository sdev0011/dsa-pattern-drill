package drill.p10_graphs.s3_uf;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class NumberOfProvincesTest {
    @Test void example() { assertEquals(2, new NumberOfProvinces().findCircleNum(new int[][] {{1, 1, 0}, {1, 1, 0}, {0, 0, 1}})); }
    @Test void isolated() { assertEquals(3, new NumberOfProvinces().findCircleNum(new int[][] {{1, 0, 0}, {0, 1, 0}, {0, 0, 1}})); }
    @Test void transitive() { assertEquals(1, new NumberOfProvinces().findCircleNum(new int[][] {{1, 1, 0}, {1, 1, 1}, {0, 1, 1}})); }
}
