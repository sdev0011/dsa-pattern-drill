package drill.p02_sliding_window.s2_shrink;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class FruitIntoBasketsTest {
    @Test void example() { assertEquals(3, new FruitIntoBaskets().totalFruit(new int[] {1, 2, 1})); }
    @Test void dropFirst() { assertEquals(3, new FruitIntoBaskets().totalFruit(new int[] {0, 1, 2, 2})); }
    @Test void middle() { assertEquals(4, new FruitIntoBaskets().totalFruit(new int[] {1, 2, 3, 2, 2})); }
    @Test void long1() { assertEquals(5, new FruitIntoBaskets().totalFruit(new int[] {3, 3, 3, 1, 2, 1, 1, 2, 3, 3, 4})); }
}
