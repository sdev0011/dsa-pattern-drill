package drill.p05_intervals.s2_sweep;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class EmployeeFreeTimeTest {
    private static List<List<int[]>> sched(int[][]... emps) { List<List<int[]>> s = new ArrayList<>(); for (int[][] e : emps) s.add(Arrays.asList(e)); return s; }
    @Test void example() { assertArrayEquals(new int[][] {{3, 4}}, new EmployeeFreeTime().employeeFreeTime(sched(new int[][] {{1, 2}, {5, 6}}, new int[][] {{1, 3}}, new int[][] {{4, 10}})).toArray(new int[0][])); }
    @Test void twoGaps() { assertArrayEquals(new int[][] {{5, 6}, {7, 9}}, new EmployeeFreeTime().employeeFreeTime(sched(new int[][] {{1, 3}, {6, 7}}, new int[][] {{2, 4}}, new int[][] {{2, 5}, {9, 12}})).toArray(new int[0][])); }
    @Test void touchingLeavesNoGap() { assertArrayEquals(new int[][] {}, new EmployeeFreeTime().employeeFreeTime(sched(new int[][] {{1, 3}}, new int[][] {{3, 4}})).toArray(new int[0][])); }
}
