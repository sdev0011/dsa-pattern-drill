package drill.p02_sliding_window.s3_exactly;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class SubarrayProductLessThanKTest {
    @Test void example() { assertEquals(8, new SubarrayProductLessThanK().numSubarrayProductLessThanK(new int[] {10, 5, 2, 6}, 100)); }
    @Test void kZero() { assertEquals(0, new SubarrayProductLessThanK().numSubarrayProductLessThanK(new int[] {1, 2, 3}, 0)); }
    @Test void kOne() { assertEquals(0, new SubarrayProductLessThanK().numSubarrayProductLessThanK(new int[] {1, 1, 1}, 1)); }
    @Test void ones() { assertEquals(6, new SubarrayProductLessThanK().numSubarrayProductLessThanK(new int[] {1, 1, 1}, 2)); }
}
