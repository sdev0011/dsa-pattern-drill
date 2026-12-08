package drill.p13_greedy.s2_reach;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class CandyTest {
    @Test void example() { assertEquals(5, new Candy().candy(new int[] {1, 0, 2})); }
    @Test void equalNeighbours() { assertEquals(4, new Candy().candy(new int[] {1, 2, 2})); }
    @Test void descendingRun() { assertEquals(7, new Candy().candy(new int[] {1, 3, 2, 2, 1})); }
    @Test void plateau() { assertEquals(13, new Candy().candy(new int[] {1, 2, 87, 87, 87, 2, 1})); }
}
