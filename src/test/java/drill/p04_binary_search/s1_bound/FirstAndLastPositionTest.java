package drill.p04_binary_search.s1_bound;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class FirstAndLastPositionTest {
    @Test void example() { assertArrayEquals(new int[] {3, 4}, new FirstAndLastPosition().searchRange(new int[] {5, 7, 7, 8, 8, 10}, 8)); }
    @Test void missing() { assertArrayEquals(new int[] {-1, -1}, new FirstAndLastPosition().searchRange(new int[] {5, 7, 7, 8, 8, 10}, 6)); }
    @Test void empty() { assertArrayEquals(new int[] {-1, -1}, new FirstAndLastPosition().searchRange(new int[] {}, 0)); }
    @Test void allSame() { assertArrayEquals(new int[] {0, 1}, new FirstAndLastPosition().searchRange(new int[] {2, 2}, 2)); }
    @Test void maxValue() { assertArrayEquals(new int[] {1, 2}, new FirstAndLastPosition().searchRange(new int[] {1, Integer.MAX_VALUE, Integer.MAX_VALUE}, Integer.MAX_VALUE)); }
}
