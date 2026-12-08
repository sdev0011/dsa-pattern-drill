package drill.p08_heap.s2_median;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class SlidingWindowMedianTest {
    @Test void example() { assertArrayEquals(new double[] {1, -1, -1, 3, 5, 6}, new SlidingWindowMedian().medianSlidingWindow(new int[] {1, 3, -1, -3, 5, 3, 6, 7}, 3), 1e-9); }
    @Test void duplicates() { assertArrayEquals(new double[] {2, 3, 3, 3, 2, 3, 2}, new SlidingWindowMedian().medianSlidingWindow(new int[] {1, 2, 3, 4, 2, 3, 1, 4, 2}, 3), 1e-9); }
    @Test void evenWindow() { assertArrayEquals(new double[] {2.5, 3, 2.5}, new SlidingWindowMedian().medianSlidingWindow(new int[] {1, 4, 2, 3}, 2), 1e-9); }
    @Test void noIntOverflow() { assertArrayEquals(new double[] {2147483647.0}, new SlidingWindowMedian().medianSlidingWindow(new int[] {Integer.MAX_VALUE, Integer.MAX_VALUE}, 2), 1e-9); }
    @Test void allEqual() { assertArrayEquals(new double[] {5, 5, 5}, new SlidingWindowMedian().medianSlidingWindow(new int[] {5, 5, 5, 5}, 2), 1e-9); }
}
