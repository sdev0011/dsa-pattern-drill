package drill.p13_greedy.s2_reach;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class GasStationTest {
    @Test void example() { assertEquals(3, new GasStation().canCompleteCircuit(new int[] {1, 2, 3, 4, 5}, new int[] {3, 4, 5, 1, 2})); }
    @Test void impossible() { assertEquals(-1, new GasStation().canCompleteCircuit(new int[] {2, 3, 4}, new int[] {3, 4, 3})); }
    @Test void single() { assertEquals(0, new GasStation().canCompleteCircuit(new int[] {5}, new int[] {4})); }
    @Test void startAtZero() { assertEquals(0, new GasStation().canCompleteCircuit(new int[] {3, 1, 1}, new int[] {1, 2, 2})); }
}
