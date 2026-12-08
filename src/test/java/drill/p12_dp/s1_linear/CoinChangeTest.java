package drill.p12_dp.s1_linear;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class CoinChangeTest {
    @Test void example() { assertEquals(3, new CoinChange().coinChange(new int[] {1, 2, 5}, 11)); }
    @Test void impossible() { assertEquals(-1, new CoinChange().coinChange(new int[] {2}, 3)); }
    @Test void zero() { assertEquals(0, new CoinChange().coinChange(new int[] {1}, 0)); }
    @Test void greedyFails() { assertEquals(20, new CoinChange().coinChange(new int[] {186, 419, 83, 408}, 6249)); }
}
