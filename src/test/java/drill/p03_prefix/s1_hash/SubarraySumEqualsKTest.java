package drill.p03_prefix.s1_hash;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class SubarraySumEqualsKTest {
    @Test void example() { assertEquals(2, new SubarraySumEqualsK().subarraySum(new int[] {1, 1, 1}, 2)); }
    @Test void second() { assertEquals(2, new SubarraySumEqualsK().subarraySum(new int[] {1, 2, 3}, 3)); }
    @Test void zeroTargetWithNegatives() { assertEquals(3, new SubarraySumEqualsK().subarraySum(new int[] {1, -1, 0}, 0)); }
    @Test void mixed() { assertEquals(4, new SubarraySumEqualsK().subarraySum(new int[] {3, 4, 7, 2, -3, 1, 4, 2}, 7)); }
}
