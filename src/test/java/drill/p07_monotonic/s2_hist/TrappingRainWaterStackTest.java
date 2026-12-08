package drill.p07_monotonic.s2_hist;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class TrappingRainWaterStackTest {
    @Test void example() { assertEquals(6, new TrappingRainWaterStack().trap(new int[] {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1})); }
    @Test void deepValley() { assertEquals(9, new TrappingRainWaterStack().trap(new int[] {4, 2, 0, 3, 2, 5})); }
    @Test void interiorValley() { assertEquals(1, new TrappingRainWaterStack().trap(new int[] {4, 2, 3})); }
    @Test void flat() { assertEquals(0, new TrappingRainWaterStack().trap(new int[] {2, 2, 2})); }
}
