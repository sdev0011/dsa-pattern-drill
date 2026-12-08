package drill.p16_long_prompts;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class TrafficBudgetTest {
    private static final long[][] SHIFTS = {{0, 2, 5}, {1, 4, 3}, {3, 3, -1}};
    @Test void loads() { assertArrayEquals(new long[] {5, 8, 8, 2, 3}, new TrafficBudget().loads(5, SHIFTS)); }
    @Test void lastBucketIsUpdated() { assertArrayEquals(new long[] {0, 0, 7}, new TrafficBudget().loads(3, new long[][] {{2, 2, 7}})); }
    @Test void overflow() { assertEquals(9, new TrafficBudget().overflow(new long[] {5, 8, 8, 2, 3}, 4)); }
    @Test void zeroBudget() { assertEquals(8, new TrafficBudget().minCapacity(new long[] {5, 8, 8, 2, 3}, 0)); }
    @Test void someBudget() { assertEquals(7, new TrafficBudget().minCapacity(new long[] {5, 8, 8, 2, 3}, 2)); }
    @Test void hugeBudget() { assertEquals(0, new TrafficBudget().minCapacity(new long[] {5, 8, 8, 2, 3}, 1000)); }
    @Test void needs64Bits() {
        TrafficBudget t = new TrafficBudget();
        long[] load = t.loads(3, new long[][] {{0, 2, 3_000_000_000L}, {1, 1, 3_000_000_000L}});
        assertArrayEquals(new long[] {3_000_000_000L, 6_000_000_000L, 3_000_000_000L}, load);
        assertEquals(6_000_000_000L, t.minCapacity(load, 0));
    }
}
