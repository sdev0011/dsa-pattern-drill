package drill.p08_heap.s3_kway;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class KthSmallestInSortedMatrixTest {
    @Test void example() { assertEquals(13, new KthSmallestInSortedMatrix().kthSmallest(new int[][] {{1, 5, 9}, {10, 11, 13}, {12, 13, 15}}, 8)); }
    @Test void single() { assertEquals(-5, new KthSmallestInSortedMatrix().kthSmallest(new int[][] {{-5}}, 1)); }
    @Test void duplicates() { assertEquals(1, new KthSmallestInSortedMatrix().kthSmallest(new int[][] {{1, 2}, {1, 3}}, 2)); }
    @Test void last() { assertEquals(15, new KthSmallestInSortedMatrix().kthSmallest(new int[][] {{1, 5, 9}, {10, 11, 13}, {12, 13, 15}}, 9)); }
}
