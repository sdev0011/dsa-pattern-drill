package drill.p08_heap.s1_topk;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class KthLargestInStreamTest {
    @Test void example() {
        KthLargestInStream s = new KthLargestInStream(3, new int[] {4, 5, 8, 2});
        assertEquals(4, s.add(3)); assertEquals(5, s.add(5)); assertEquals(5, s.add(10)); assertEquals(8, s.add(9)); assertEquals(8, s.add(4));
    }
    @Test void startsEmpty() { KthLargestInStream s = new KthLargestInStream(1, new int[] {}); assertEquals(-3, s.add(-3)); assertEquals(-2, s.add(-2)); }
}
