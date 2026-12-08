package drill.p16_long_prompts;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class StreamAnalyticsDeskTest {
    @Test void negativesBreakAWindow() { assertEquals(4, new StreamAnalyticsDesk().countSumK(new int[] {1, -1, 1, -1}, 0)); }
    @Test void countMixed() { assertEquals(4, new StreamAnalyticsDesk().countSumK(new int[] {3, 4, 7, 2, -3, 1, 4, 2}, 7)); }
    @Test void twoDistinct() { assertEquals(4, new StreamAnalyticsDesk().longestTwoDistinct(new int[] {1, 2, 1, 2, 3})); }
    @Test void twoDistinctSingle() { assertEquals(1, new StreamAnalyticsDesk().longestTwoDistinct(new int[] {5})); }
    @Test void medians() { assertArrayEquals(new int[] {1, -1, -1, 3, 5, 6}, new StreamAnalyticsDesk().windowMedians(new int[] {1, 3, -1, -3, 5, 3, 6, 7}, 3)); }
    @Test void windowOfOne() { assertArrayEquals(new int[] {5, 5, 5}, new StreamAnalyticsDesk().windowMedians(new int[] {5, 5, 5}, 1)); }
    @Test void extremes() { assertArrayEquals(new int[] {0}, new StreamAnalyticsDesk().windowMedians(new int[] {Integer.MAX_VALUE, Integer.MIN_VALUE, 0}, 3)); }
    @Test void duplicatesLeaveCorrectly() { assertArrayEquals(new int[] {2, 2, 2}, new StreamAnalyticsDesk().windowMedians(new int[] {2, 2, 1, 2, 3}, 3)); }
}
