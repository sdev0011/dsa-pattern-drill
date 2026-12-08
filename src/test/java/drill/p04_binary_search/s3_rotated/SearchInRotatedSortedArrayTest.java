package drill.p04_binary_search.s3_rotated;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class SearchInRotatedSortedArrayTest {
    @Test void example() { assertEquals(4, new SearchInRotatedSortedArray().search(new int[] {4, 5, 6, 7, 0, 1, 2}, 0)); }
    @Test void missing() { assertEquals(-1, new SearchInRotatedSortedArray().search(new int[] {4, 5, 6, 7, 0, 1, 2}, 3)); }
    @Test void single() { assertEquals(-1, new SearchInRotatedSortedArray().search(new int[] {1}, 0)); }
    @Test void two() { assertEquals(1, new SearchInRotatedSortedArray().search(new int[] {3, 1}, 1)); }
    @Test void firstIndex() { assertEquals(0, new SearchInRotatedSortedArray().search(new int[] {5, 1, 3}, 5)); }
}
