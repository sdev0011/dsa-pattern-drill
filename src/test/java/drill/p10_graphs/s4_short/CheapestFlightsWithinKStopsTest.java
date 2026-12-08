package drill.p10_graphs.s4_short;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class CheapestFlightsWithinKStopsTest {
    @Test void example() { assertEquals(700, new CheapestFlightsWithinKStops().findCheapestPrice(4, new int[][] {{0, 1, 100}, {1, 2, 100}, {2, 0, 100}, {1, 3, 600}, {2, 3, 200}}, 0, 3, 1)); }
    @Test void oneStop() { assertEquals(200, new CheapestFlightsWithinKStops().findCheapestPrice(3, new int[][] {{0, 1, 100}, {1, 2, 100}, {0, 2, 500}}, 0, 2, 1)); }
    @Test void direct() { assertEquals(500, new CheapestFlightsWithinKStops().findCheapestPrice(3, new int[][] {{0, 1, 100}, {1, 2, 100}, {0, 2, 500}}, 0, 2, 0)); }
    @Test void plainDijkstraIsWrong() { assertEquals(6, new CheapestFlightsWithinKStops().findCheapestPrice(4, new int[][] {{0, 1, 1}, {0, 2, 5}, {1, 2, 1}, {2, 3, 1}}, 0, 3, 1)); }
    @Test void unreachable() { assertEquals(-1, new CheapestFlightsWithinKStops().findCheapestPrice(3, new int[][] {{0, 1, 100}}, 0, 2, 5)); }
}
