package drill.p08_heap.s2_median;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class FindMedianFromDataStreamTest {
    @Test void example() { FindMedianFromDataStream m = new FindMedianFromDataStream(); m.addNum(1); m.addNum(2); assertEquals(1.5, m.findMedian(), 1e-9); m.addNum(3); assertEquals(2.0, m.findMedian(), 1e-9); }
    @Test void negatives() { FindMedianFromDataStream m = new FindMedianFromDataStream(); m.addNum(-1); assertEquals(-1.0, m.findMedian(), 1e-9); m.addNum(-2); assertEquals(-1.5, m.findMedian(), 1e-9); }
    @Test void noIntOverflow() { FindMedianFromDataStream m = new FindMedianFromDataStream(); m.addNum(Integer.MAX_VALUE); m.addNum(Integer.MAX_VALUE); assertEquals(2147483647.0, m.findMedian(), 1e-9); }
    @Test void descendingInserts() { FindMedianFromDataStream m = new FindMedianFromDataStream(); for (int x = 10; x >= 1; x--) m.addNum(x); assertEquals(5.5, m.findMedian(), 1e-9); }
}
