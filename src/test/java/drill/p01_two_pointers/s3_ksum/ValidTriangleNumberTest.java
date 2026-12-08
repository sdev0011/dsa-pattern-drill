package drill.p01_two_pointers.s3_ksum;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class ValidTriangleNumberTest {
    @Test void example() { assertEquals(3, new ValidTriangleNumber().triangleNumber(new int[] {2, 2, 3, 4})); }
    @Test void second() { assertEquals(4, new ValidTriangleNumber().triangleNumber(new int[] {4, 2, 3, 4})); }
    @Test void zeros() { assertEquals(0, new ValidTriangleNumber().triangleNumber(new int[] {0, 0, 0})); }
    @Test void ones() { assertEquals(1, new ValidTriangleNumber().triangleNumber(new int[] {1, 1, 1})); }
    @Test void degenerateIsNot() { assertEquals(0, new ValidTriangleNumber().triangleNumber(new int[] {1, 2, 3})); }
}
