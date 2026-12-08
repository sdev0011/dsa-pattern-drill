package drill.p04_binary_search.s3_rotated;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class FindMinimumInRotatedSortedArrayTest {
    @Test void example() { assertEquals(1, new FindMinimumInRotatedSortedArray().findMin(new int[] {3, 4, 5, 1, 2})); }
    @Test void second() { assertEquals(0, new FindMinimumInRotatedSortedArray().findMin(new int[] {4, 5, 6, 7, 0, 1, 2})); }
    @Test void notRotated() { assertEquals(11, new FindMinimumInRotatedSortedArray().findMin(new int[] {11, 13, 15, 17})); }
    @Test void two() { assertEquals(1, new FindMinimumInRotatedSortedArray().findMin(new int[] {2, 1})); }
}
