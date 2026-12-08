package drill.p13_greedy.s3_exchange;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class MaximumUnitsOnTruckTest {
    @Test void example() { assertEquals(8, new MaximumUnitsOnTruck().maximumUnits(new int[][] {{1, 3}, {2, 2}, {3, 1}}, 4)); }
    @Test void second() { assertEquals(91, new MaximumUnitsOnTruck().maximumUnits(new int[][] {{5, 10}, {2, 5}, {4, 7}, {3, 9}}, 10)); }
    @Test void truckBigEnough() { assertEquals(5, new MaximumUnitsOnTruck().maximumUnits(new int[][] {{1, 5}}, 10)); }
}
