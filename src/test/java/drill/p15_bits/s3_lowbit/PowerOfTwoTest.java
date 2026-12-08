package drill.p15_bits.s3_lowbit;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class PowerOfTwoTest {
    @Test void one() { assertTrue(new PowerOfTwo().isPowerOfTwo(1)); }
    @Test void sixteen() { assertTrue(new PowerOfTwo().isPowerOfTwo(16)); }
    @Test void three() { assertFalse(new PowerOfTwo().isPowerOfTwo(3)); }
    @Test void zero() { assertFalse(new PowerOfTwo().isPowerOfTwo(0)); }
    @Test void negative() { assertFalse(new PowerOfTwo().isPowerOfTwo(-16)); }
    @Test void minValue() { assertFalse(new PowerOfTwo().isPowerOfTwo(Integer.MIN_VALUE)); }
}
