package drill.p05_intervals.s1_merge;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class MergeIntervalsTest {
    @Test void example() { assertArrayEquals(new int[][] {{1, 6}, {8, 10}, {15, 18}}, new MergeIntervals().merge(new int[][] {{1, 3}, {2, 6}, {8, 10}, {15, 18}})); }
    @Test void touching() { assertArrayEquals(new int[][] {{1, 5}}, new MergeIntervals().merge(new int[][] {{1, 4}, {4, 5}})); }
    @Test void unsorted() { assertArrayEquals(new int[][] {{0, 4}}, new MergeIntervals().merge(new int[][] {{1, 4}, {0, 4}})); }
    @Test void contained() { assertArrayEquals(new int[][] {{1, 4}}, new MergeIntervals().merge(new int[][] {{1, 4}, {2, 3}})); }
    @Test void separate() { assertArrayEquals(new int[][] {{1, 2}, {3, 4}}, new MergeIntervals().merge(new int[][] {{3, 4}, {1, 2}})); }
}
