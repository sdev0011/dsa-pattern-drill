package drill.p03_prefix.s1_hash;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class SubarraySumsDivisibleByKTest {
    @Test void example() { assertEquals(7, new SubarraySumsDivisibleByK().subarraysDivByK(new int[] {4, 5, 0, -2, -3, 1}, 5)); }
    @Test void none() { assertEquals(0, new SubarraySumsDivisibleByK().subarraysDivByK(new int[] {5}, 9)); }
    @Test void negativeRemainder() { assertEquals(2, new SubarraySumsDivisibleByK().subarraysDivByK(new int[] {-1, 2, 9}, 2)); }
    @Test void allNegative() { assertEquals(3, new SubarraySumsDivisibleByK().subarraysDivByK(new int[] {-3, -3}, 3)); }
}
