package drill.p08_heap.s2_median;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class IPOTest {
    @Test void example() { assertEquals(4, new IPO().findMaximizedCapital(2, 0, new int[] {1, 2, 3}, new int[] {0, 1, 1})); }
    @Test void all() { assertEquals(6, new IPO().findMaximizedCapital(3, 0, new int[] {1, 2, 3}, new int[] {0, 1, 2})); }
    @Test void cannotAffordAny() { assertEquals(0, new IPO().findMaximizedCapital(1, 0, new int[] {1}, new int[] {1})); }
    @Test void greedyByProfitAmongAffordable() { assertEquals(13, new IPO().findMaximizedCapital(2, 1, new int[] {2, 10, 1}, new int[] {1, 3, 0})); }
}
