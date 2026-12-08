package drill.p02_sliding_window.s1_fixed;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class MaximumAverageSubarrayTest {
    @Test void example() { assertEquals(12.75, new MaximumAverageSubarray().findMaxAverage(new int[] {1, 12, -5, -6, 50, 3}, 4), 1e-9); }
    @Test void single() { assertEquals(5.0, new MaximumAverageSubarray().findMaxAverage(new int[] {5}, 1), 1e-9); }
    @Test void allNegative() { assertEquals(-1.5, new MaximumAverageSubarray().findMaxAverage(new int[] {-1, -2, -3}, 2), 1e-9); }
    @Test void wholeArray() { assertEquals(2.0, new MaximumAverageSubarray().findMaxAverage(new int[] {1, 2, 3}, 3), 1e-9); }
}
