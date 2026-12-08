package drill.p07_monotonic.s1_next;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class OnlineStockSpanTest {
    @Test void example() {
        OnlineStockSpan s = new OnlineStockSpan();
        int[] prices = {100, 80, 60, 70, 60, 75, 85}, spans = {1, 1, 1, 2, 1, 4, 6};
        for (int i = 0; i < prices.length; i++) assertEquals(spans[i], s.next(prices[i]), "day " + i);
    }
    @Test void equalPricesExtend() { OnlineStockSpan s = new OnlineStockSpan(); s.next(5); s.next(5); assertEquals(3, s.next(5)); }
}
