package drill.p07_monotonic.s1_next;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class SumOfSubarrayMinimumsTest {
    @Test void example() { assertEquals(17, new SumOfSubarrayMinimums().sumSubarrayMins(new int[] {3, 1, 2, 4})); }
    @Test void second() { assertEquals(444, new SumOfSubarrayMinimums().sumSubarrayMins(new int[] {11, 81, 94, 43, 3})); }
    @Test void duplicates() { assertEquals(6, new SumOfSubarrayMinimums().sumSubarrayMins(new int[] {2, 2})); }
    @Test void allOnes() { assertEquals(6, new SumOfSubarrayMinimums().sumSubarrayMins(new int[] {1, 1, 1})); }
}
