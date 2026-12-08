package drill.p04_binary_search.s2_answer;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class CapacityToShipPackagesTest {
    @Test void example() { assertEquals(15, new CapacityToShipPackages().shipWithinDays(new int[] {1, 2, 3, 4, 5, 6, 7, 8, 9, 10}, 5)); }
    @Test void second() { assertEquals(6, new CapacityToShipPackages().shipWithinDays(new int[] {3, 2, 2, 4, 1, 4}, 3)); }
    @Test void third() { assertEquals(3, new CapacityToShipPackages().shipWithinDays(new int[] {1, 2, 3, 1, 1}, 4)); }
    @Test void oneDay() { assertEquals(10, new CapacityToShipPackages().shipWithinDays(new int[] {1, 2, 3, 4}, 1)); }
}
