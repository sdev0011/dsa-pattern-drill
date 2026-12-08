package drill.p15_bits.s3_lowbit;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class NumberOf1BitsTest {
    @Test void eleven() { assertEquals(3, new NumberOf1Bits().hammingWeight(11)); }
    @Test void powerOfTwo() { assertEquals(1, new NumberOf1Bits().hammingWeight(128)); }
    @Test void unsignedNegative() { assertEquals(31, new NumberOf1Bits().hammingWeight(-3)); }
    @Test void signBitOnly() { assertEquals(1, new NumberOf1Bits().hammingWeight(Integer.MIN_VALUE)); }
    @Test void zero() { assertEquals(0, new NumberOf1Bits().hammingWeight(0)); }
}
