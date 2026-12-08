package drill.p07_monotonic.s3_deque;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class ShortestSubarraySumAtLeastKTest {
    @Test void single() { assertEquals(1, new ShortestSubarraySumAtLeastK().shortestSubarray(new int[] {1}, 1)); }
    @Test void none() { assertEquals(-1, new ShortestSubarraySumAtLeastK().shortestSubarray(new int[] {1, 2}, 4)); }
    @Test void negativeInside() { assertEquals(3, new ShortestSubarraySumAtLeastK().shortestSubarray(new int[] {2, -1, 2}, 3)); }
    @Test void longer() { assertEquals(3, new ShortestSubarraySumAtLeastK().shortestSubarray(new int[] {84, -37, 32, 40, 95}, 167)); }
    @Test void shrinkWindowFails() { assertEquals(3, new ShortestSubarraySumAtLeastK().shortestSubarray(new int[] {-28, 81, -20, 28, -29}, 89)); }
}
