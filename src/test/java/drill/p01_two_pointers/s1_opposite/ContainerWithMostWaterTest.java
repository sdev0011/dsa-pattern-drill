package drill.p01_two_pointers.s1_opposite;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class ContainerWithMostWaterTest {
    @Test void example() { assertEquals(49, new ContainerWithMostWater().maxArea(new int[] {1, 8, 6, 2, 5, 4, 8, 3, 7})); }
    @Test void twoLines() { assertEquals(1, new ContainerWithMostWater().maxArea(new int[] {1, 1})); }
    @Test void endsWin() { assertEquals(16, new ContainerWithMostWater().maxArea(new int[] {4, 3, 2, 1, 4})); }
    @Test void small() { assertEquals(2, new ContainerWithMostWater().maxArea(new int[] {1, 2, 1})); }
}
