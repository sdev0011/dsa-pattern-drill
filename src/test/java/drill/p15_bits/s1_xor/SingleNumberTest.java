package drill.p15_bits.s1_xor;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class SingleNumberTest {
    @Test void example() { assertEquals(1, new SingleNumber().singleNumber(new int[] {2, 2, 1})); }
    @Test void second() { assertEquals(4, new SingleNumber().singleNumber(new int[] {4, 1, 2, 1, 2})); }
    @Test void single() { assertEquals(1, new SingleNumber().singleNumber(new int[] {1})); }
    @Test void negative() { assertEquals(-3, new SingleNumber().singleNumber(new int[] {-3, 5, 5})); }
}
