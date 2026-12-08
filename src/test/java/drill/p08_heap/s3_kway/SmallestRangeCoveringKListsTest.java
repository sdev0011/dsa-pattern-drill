package drill.p08_heap.s3_kway;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class SmallestRangeCoveringKListsTest {
    @Test void example() { assertArrayEquals(new int[] {20, 24}, new SmallestRangeCoveringKLists().smallestRange(List.of(List.of(4, 10, 15, 24, 26), List.of(0, 9, 12, 20), List.of(5, 18, 22, 30)))); }
    @Test void identicalLists() { assertArrayEquals(new int[] {1, 1}, new SmallestRangeCoveringKLists().smallestRange(List.of(List.of(1, 2, 3), List.of(1, 2, 3), List.of(1, 2, 3)))); }
    @Test void singletons() { assertArrayEquals(new int[] {1, 3}, new SmallestRangeCoveringKLists().smallestRange(List.of(List.of(1), List.of(2), List.of(3)))); }
    @Test void tieTakesSmallerStart() { assertArrayEquals(new int[] {1, 2}, new SmallestRangeCoveringKLists().smallestRange(List.of(List.of(1, 5), List.of(2, 6)))); }
}
