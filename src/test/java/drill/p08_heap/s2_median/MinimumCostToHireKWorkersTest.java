package drill.p08_heap.s2_median;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class MinimumCostToHireKWorkersTest {
    @Test void example() { assertEquals(105.0, new MinimumCostToHireKWorkers().mincostToHireWorkers(new int[] {10, 20, 5}, new int[] {70, 50, 30}, 2), 1e-5); }
    @Test void second() { assertEquals(30.66667, new MinimumCostToHireKWorkers().mincostToHireWorkers(new int[] {3, 1, 10, 10, 1}, new int[] {4, 8, 2, 2, 7}, 3), 1e-5); }
    @Test void one() { assertEquals(3.0, new MinimumCostToHireKWorkers().mincostToHireWorkers(new int[] {1, 2}, new int[] {5, 3}, 1), 1e-5); }
}
