package drill.p04_binary_search.s3_rotated;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class FindMinimumInRotatedSortedArrayIITest {
    @Test void sorted() { assertEquals(1, new FindMinimumInRotatedSortedArrayII().findMin(new int[] {1, 3, 5})); }
    @Test void example() { assertEquals(0, new FindMinimumInRotatedSortedArrayII().findMin(new int[] {2, 2, 2, 0, 1})); }
    @Test void equalEnds() { assertEquals(1, new FindMinimumInRotatedSortedArrayII().findMin(new int[] {3, 1, 3})); }
    @Test void allSame() { assertEquals(1, new FindMinimumInRotatedSortedArrayII().findMin(new int[] {1, 1, 1, 1})); }
    @Test void hiddenDip() { assertEquals(1, new FindMinimumInRotatedSortedArrayII().findMin(new int[] {10, 1, 10, 10, 10})); }
}
