package drill.p12_dp.s3_grid;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class BurstBalloonsTest {
    @Test void example() { assertEquals(167, new BurstBalloons().maxCoins(new int[] {3, 1, 5, 8})); }
    @Test void two() { assertEquals(10, new BurstBalloons().maxCoins(new int[] {1, 5})); }
    @Test void single() { assertEquals(7, new BurstBalloons().maxCoins(new int[] {7})); }
}
