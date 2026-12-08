package drill.p05_intervals.s3_schedule;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class MinimumArrowsToBurstBalloonsTest {
    @Test void example() { assertEquals(2, new MinimumArrowsToBurstBalloons().findMinArrowShots(new int[][] {{10, 16}, {2, 8}, {1, 6}, {7, 12}})); }
    @Test void disjoint() { assertEquals(4, new MinimumArrowsToBurstBalloons().findMinArrowShots(new int[][] {{1, 2}, {3, 4}, {5, 6}, {7, 8}})); }
    @Test void touchingShare() { assertEquals(2, new MinimumArrowsToBurstBalloons().findMinArrowShots(new int[][] {{1, 2}, {2, 3}, {3, 4}, {4, 5}})); }
    @Test void extremeValues() { assertEquals(2, new MinimumArrowsToBurstBalloons().findMinArrowShots(new int[][] {{-2147483646, -2147483645}, {2147483646, 2147483647}})); }
}
