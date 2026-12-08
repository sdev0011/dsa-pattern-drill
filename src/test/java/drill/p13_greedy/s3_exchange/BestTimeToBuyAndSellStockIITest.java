package drill.p13_greedy.s3_exchange;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class BestTimeToBuyAndSellStockIITest {
    @Test void example() { assertEquals(7, new BestTimeToBuyAndSellStockII().maxProfit(new int[] {7, 1, 5, 3, 6, 4})); }
    @Test void rising() { assertEquals(4, new BestTimeToBuyAndSellStockII().maxProfit(new int[] {1, 2, 3, 4, 5})); }
    @Test void falling() { assertEquals(0, new BestTimeToBuyAndSellStockII().maxProfit(new int[] {7, 6, 4, 3, 1})); }
}
