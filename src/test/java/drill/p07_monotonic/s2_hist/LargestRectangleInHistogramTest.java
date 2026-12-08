package drill.p07_monotonic.s2_hist;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class LargestRectangleInHistogramTest {
    private static void check(int expected, int[] h) { int[] copy = h.clone(); assertEquals(expected, new LargestRectangleInHistogram().largestRectangleArea(h)); assertArrayEquals(copy, h, "input was modified"); }
    @Test void example() { check(10, new int[] {2, 1, 5, 6, 2, 3}); }
    @Test void two() { check(4, new int[] {2, 4}); }
    @Test void equalBars() { check(6, new int[] {2, 2, 2}); }
    @Test void zero() { check(0, new int[] {0}); }
    @Test void valley() { check(5, new int[] {5, 0, 1, 1, 1, 1, 1}); }
}
