package drill.p03_prefix.s2_range;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class RangeSumQueryImmutableTest {
    @Test void example() {
        RangeSumQueryImmutable q = new RangeSumQueryImmutable(new int[] {-2, 0, 3, -5, 2, -1});
        assertEquals(1, q.sumRange(0, 2));
        assertEquals(-1, q.sumRange(2, 5));
        assertEquals(-3, q.sumRange(0, 5));
    }
    @Test void singleCell() { assertEquals(7, new RangeSumQueryImmutable(new int[] {4, 7, 1}).sumRange(1, 1)); }
}
