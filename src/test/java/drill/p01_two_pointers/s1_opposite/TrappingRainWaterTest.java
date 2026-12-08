package drill.p01_two_pointers.s1_opposite;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class TrappingRainWaterTest {
    @Test void example() { assertEquals(6, new TrappingRainWater().trap(new int[] {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1})); }
    @Test void deepValley() { assertEquals(9, new TrappingRainWater().trap(new int[] {4, 2, 0, 3, 2, 5})); }
    @Test void empty() { assertEquals(0, new TrappingRainWater().trap(new int[] {})); }
    @Test void oneBar() { assertEquals(0, new TrappingRainWater().trap(new int[] {3})); }
    @Test void descendingThenBump() { assertEquals(1, new TrappingRainWater().trap(new int[] {5, 4, 1, 2})); }
}
