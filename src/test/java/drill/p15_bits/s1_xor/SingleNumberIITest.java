package drill.p15_bits.s1_xor;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class SingleNumberIITest {
    @Test void example() { assertEquals(3, new SingleNumberII().singleNumber(new int[] {2, 2, 3, 2})); }
    @Test void second() { assertEquals(99, new SingleNumberII().singleNumber(new int[] {0, 1, 0, 1, 0, 1, 99})); }
    @Test void negatives() { assertEquals(-4, new SingleNumberII().singleNumber(new int[] {-2, -2, 1, 1, 4, 1, 4, 4, -4, -2})); }
    @Test void plainXorFails() { assertEquals(7, new SingleNumberII().singleNumber(new int[] {5, 5, 5, 7})); }
}
