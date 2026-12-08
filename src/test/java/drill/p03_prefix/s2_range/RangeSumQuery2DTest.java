package drill.p03_prefix.s2_range;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class RangeSumQuery2DTest {
    @Test void example() {
        RangeSumQuery2D q = new RangeSumQuery2D(new int[][] {{3, 0, 1, 4, 2}, {5, 6, 3, 2, 1}, {1, 2, 0, 1, 5}, {4, 1, 0, 1, 7}, {1, 0, 3, 0, 5}});
        assertEquals(8, q.sumRegion(2, 1, 4, 3));
        assertEquals(11, q.sumRegion(1, 1, 2, 2));
        assertEquals(12, q.sumRegion(1, 2, 2, 4));
        assertEquals(3, q.sumRegion(0, 0, 0, 0));
    }
    @Test void negativesAndFullMatrix() {
        RangeSumQuery2D q = new RangeSumQuery2D(new int[][] {{-1, 2}, {3, -4}});
        assertEquals(0, q.sumRegion(0, 0, 1, 1));
        assertEquals(-4, q.sumRegion(1, 1, 1, 1));
        assertEquals(-2, q.sumRegion(0, 1, 1, 1));
        assertEquals(2, q.sumRegion(1, 0, 1, 0) + q.sumRegion(0, 0, 0, 0));
    }
}
