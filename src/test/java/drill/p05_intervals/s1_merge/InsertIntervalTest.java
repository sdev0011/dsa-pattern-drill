package drill.p05_intervals.s1_merge;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class InsertIntervalTest {
    @Test void example() { assertArrayEquals(new int[][] {{1, 5}, {6, 9}}, new InsertInterval().insert(new int[][] {{1, 3}, {6, 9}}, new int[] {2, 5})); }
    @Test void spansSeveral() { assertArrayEquals(new int[][] {{1, 2}, {3, 10}, {12, 16}}, new InsertInterval().insert(new int[][] {{1, 2}, {3, 5}, {6, 7}, {8, 10}, {12, 16}}, new int[] {4, 8})); }
    @Test void intoEmpty() { assertArrayEquals(new int[][] {{5, 7}}, new InsertInterval().insert(new int[][] {}, new int[] {5, 7})); }
    @Test void atEnd() { assertArrayEquals(new int[][] {{1, 5}, {6, 8}}, new InsertInterval().insert(new int[][] {{1, 5}}, new int[] {6, 8})); }
    @Test void atStart() { assertArrayEquals(new int[][] {{1, 2}, {3, 5}}, new InsertInterval().insert(new int[][] {{3, 5}}, new int[] {1, 2})); }
    @Test void touchMerges() { assertArrayEquals(new int[][] {{1, 7}}, new InsertInterval().insert(new int[][] {{1, 5}}, new int[] {5, 7})); }
}
