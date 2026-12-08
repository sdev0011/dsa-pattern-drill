package drill.p15_bits.s1_xor;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class MissingNumberTest {
    @Test void example() { assertEquals(2, new MissingNumber().missingNumber(new int[] {3, 0, 1})); }
    @Test void last() { assertEquals(2, new MissingNumber().missingNumber(new int[] {0, 1})); }
    @Test void longer() { assertEquals(8, new MissingNumber().missingNumber(new int[] {9, 6, 4, 2, 3, 5, 7, 0, 1})); }
    @Test void zeroOnly() { assertEquals(1, new MissingNumber().missingNumber(new int[] {0})); }
}
