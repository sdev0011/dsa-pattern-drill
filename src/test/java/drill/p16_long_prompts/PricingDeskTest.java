package drill.p16_long_prompts;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class PricingDeskTest {
    @Test void cooldownOne() { assertEquals(3, new PricingDesk().maxProfitWithCooldown(new int[] {1, 2, 3, 0, 2}, 1)); }
    @Test void cooldownZeroIsGreedy() { assertEquals(4, new PricingDesk().maxProfitWithCooldown(new int[] {1, 2, 3, 0, 2}, 0)); }
    @Test void cooldownTwo() { assertEquals(2, new PricingDesk().maxProfitWithCooldown(new int[] {1, 2, 3, 0, 2}, 2)); }
    @Test void greedyDiesWithCooldown() { assertEquals(2, new PricingDesk().maxProfitWithCooldown(new int[] {1, 3, 1, 3}, 1)); }
    @Test void oneDay() { assertEquals(0, new PricingDesk().maxProfitWithCooldown(new int[] {5}, 3)); }
    @Test void twoSells() { assertEquals(7, new PricingDesk().maxProfitAtMostKSells(new int[] {3, 2, 6, 5, 0, 3}, 2)); }
    @Test void twoSellsSmall() { assertEquals(2, new PricingDesk().maxProfitAtMostKSells(new int[] {2, 4, 1}, 2)); }
    @Test void oneSell() { assertEquals(5, new PricingDesk().maxProfitAtMostKSells(new int[] {7, 1, 5, 3, 6, 4}, 1)); }
    @Test void zeroSells() { assertEquals(0, new PricingDesk().maxProfitAtMostKSells(new int[] {1, 5}, 0)); }
    @Test void plentyOfSells() { assertEquals(4, new PricingDesk().maxProfitAtMostKSells(new int[] {1, 2, 3, 4, 5}, 100)); }
}
