package drill.p07_monotonic.s1_next;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class NextGreaterElementIITest {
    @Test void example() { assertArrayEquals(new int[] {2, -1, 2}, new NextGreaterElementII().nextGreaterElements(new int[] {1, 2, 1})); }
    @Test void wrap() { assertArrayEquals(new int[] {2, 3, 4, -1, 4}, new NextGreaterElementII().nextGreaterElements(new int[] {1, 2, 3, 4, 3})); }
    @Test void equal() { assertArrayEquals(new int[] {-1, -1}, new NextGreaterElementII().nextGreaterElements(new int[] {5, 5})); }
    @Test void falling() { assertArrayEquals(new int[] {-1, 3, 3}, new NextGreaterElementII().nextGreaterElements(new int[] {3, 2, 1})); }
}
