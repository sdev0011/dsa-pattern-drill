package drill.p12_dp.s1_linear;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class HouseRobberIITest {
    @Test void example() { assertEquals(3, new HouseRobberII().rob(new int[] {2, 3, 2})); }
    @Test void second() { assertEquals(4, new HouseRobberII().rob(new int[] {1, 2, 3, 1})); }
    @Test void three() { assertEquals(3, new HouseRobberII().rob(new int[] {1, 2, 3})); }
    @Test void single() { assertEquals(7, new HouseRobberII().rob(new int[] {7})); }
    @Test void two() { assertEquals(7, new HouseRobberII().rob(new int[] {1, 7})); }
}
