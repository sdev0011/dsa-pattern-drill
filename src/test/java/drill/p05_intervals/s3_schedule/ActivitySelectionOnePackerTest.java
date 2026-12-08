package drill.p05_intervals.s3_schedule;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class ActivitySelectionOnePackerTest {
    @Test void example() { assertEquals(3, new ActivitySelectionOnePacker().maxOrders(new int[][] {{1, 4}, {3, 5}, {0, 6}, {5, 7}, {8, 9}})); }
    @Test void longFirstOrderIsATrap() { assertEquals(3, new ActivitySelectionOnePacker().maxOrders(new int[][] {{1, 10}, {2, 3}, {3, 4}, {4, 5}})); }
    @Test void none() { assertEquals(0, new ActivitySelectionOnePacker().maxOrders(new int[][] {})); }
    @Test void allSame() { assertEquals(1, new ActivitySelectionOnePacker().maxOrders(new int[][] {{2, 5}, {2, 5}})); }
}
