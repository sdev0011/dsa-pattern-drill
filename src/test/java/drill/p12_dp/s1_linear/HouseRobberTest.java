package drill.p12_dp.s1_linear;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class HouseRobberTest {
    @Test void example() { assertEquals(4, new HouseRobber().rob(new int[] {1, 2, 3, 1})); }
    @Test void second() { assertEquals(12, new HouseRobber().rob(new int[] {2, 7, 9, 3, 1})); }
    @Test void single() { assertEquals(5, new HouseRobber().rob(new int[] {5})); }
    @Test void skipTwo() { assertEquals(4, new HouseRobber().rob(new int[] {2, 1, 1, 2})); }
}
