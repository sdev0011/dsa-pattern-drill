package drill.p03_prefix.s2_range;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class ProductOfArrayExceptSelfTest {
    @Test void example() { assertArrayEquals(new int[] {24, 12, 8, 6}, new ProductOfArrayExceptSelf().productExceptSelf(new int[] {1, 2, 3, 4})); }
    @Test void oneZero() { assertArrayEquals(new int[] {0, 0, 9, 0, 0}, new ProductOfArrayExceptSelf().productExceptSelf(new int[] {-1, 1, 0, -3, 3})); }
    @Test void twoZeros() { assertArrayEquals(new int[] {0, 0}, new ProductOfArrayExceptSelf().productExceptSelf(new int[] {0, 0})); }
    @Test void pair() { assertArrayEquals(new int[] {5, 2}, new ProductOfArrayExceptSelf().productExceptSelf(new int[] {2, 5})); }
}
