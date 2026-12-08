package drill.p04_binary_search.s1_bound;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class SingleElementInSortedArrayTest {
    @Test void example() { assertEquals(2, new SingleElementInSortedArray().singleNonDuplicate(new int[] {1, 1, 2, 3, 3, 4, 4, 8, 8})); }
    @Test void second() { assertEquals(10, new SingleElementInSortedArray().singleNonDuplicate(new int[] {3, 3, 7, 7, 10, 11, 11})); }
    @Test void single() { assertEquals(1, new SingleElementInSortedArray().singleNonDuplicate(new int[] {1})); }
    @Test void last() { assertEquals(2, new SingleElementInSortedArray().singleNonDuplicate(new int[] {1, 1, 2})); }
    @Test void first() { assertEquals(0, new SingleElementInSortedArray().singleNonDuplicate(new int[] {0, 1, 1})); }
}
