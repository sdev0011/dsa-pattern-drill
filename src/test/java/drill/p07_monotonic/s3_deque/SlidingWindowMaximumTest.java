package drill.p07_monotonic.s3_deque;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class SlidingWindowMaximumTest {
    @Test void example() { assertArrayEquals(new int[] {3, 3, 5, 5, 6, 7}, new SlidingWindowMaximum().maxSlidingWindow(new int[] {1, 3, -1, -3, 5, 3, 6, 7}, 3)); }
    @Test void single() { assertArrayEquals(new int[] {1}, new SlidingWindowMaximum().maxSlidingWindow(new int[] {1}, 1)); }
    @Test void falling() { assertArrayEquals(new int[] {9, 8}, new SlidingWindowMaximum().maxSlidingWindow(new int[] {9, 8, 7}, 2)); }
    @Test void expiry() { assertArrayEquals(new int[] {3, 3, 2, 5}, new SlidingWindowMaximum().maxSlidingWindow(new int[] {1, 3, 1, 2, 0, 5}, 3)); }
}
