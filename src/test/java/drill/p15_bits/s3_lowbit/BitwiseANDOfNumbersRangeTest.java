package drill.p15_bits.s3_lowbit;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class BitwiseANDOfNumbersRangeTest {
    @Test void example() { assertEquals(4, new BitwiseANDOfNumbersRange().rangeBitwiseAnd(5, 7)); }
    @Test void zero() { assertEquals(0, new BitwiseANDOfNumbersRange().rangeBitwiseAnd(0, 0)); }
    @Test void wide() { assertEquals(0, new BitwiseANDOfNumbersRange().rangeBitwiseAnd(1, Integer.MAX_VALUE)); }
    @Test void topOfRange() { assertEquals(2147483646, new BitwiseANDOfNumbersRange().rangeBitwiseAnd(2147483646, 2147483647)); }
    @Test void same() { assertEquals(12, new BitwiseANDOfNumbersRange().rangeBitwiseAnd(12, 12)); }
}
