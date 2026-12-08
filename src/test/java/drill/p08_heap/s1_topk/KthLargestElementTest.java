package drill.p08_heap.s1_topk;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class KthLargestElementTest {
    @Test void example() { assertEquals(5, new KthLargestElement().findKthLargest(new int[] {3, 2, 1, 5, 6, 4}, 2)); }
    @Test void duplicatesCount() { assertEquals(4, new KthLargestElement().findKthLargest(new int[] {3, 2, 3, 1, 2, 4, 5, 5, 6}, 4)); }
    @Test void single() { assertEquals(1, new KthLargestElement().findKthLargest(new int[] {1}, 1)); }
    @Test void negatives() { assertEquals(-1, new KthLargestElement().findKthLargest(new int[] {-1, -1}, 2)); }
}
