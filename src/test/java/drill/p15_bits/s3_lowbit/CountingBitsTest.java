package drill.p15_bits.s3_lowbit;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class CountingBitsTest {
    @Test void two() { assertArrayEquals(new int[] {0, 1, 1}, new CountingBits().countBits(2)); }
    @Test void five() { assertArrayEquals(new int[] {0, 1, 1, 2, 1, 2}, new CountingBits().countBits(5)); }
    @Test void zero() { assertArrayEquals(new int[] {0}, new CountingBits().countBits(0)); }
}
