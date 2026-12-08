package drill.p03_prefix.s2_range;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class FindPivotIndexTest {
    @Test void example() { assertEquals(3, new FindPivotIndex().pivotIndex(new int[] {1, 7, 3, 6, 5, 6})); }
    @Test void none() { assertEquals(-1, new FindPivotIndex().pivotIndex(new int[] {1, 2, 3})); }
    @Test void firstIndex() { assertEquals(0, new FindPivotIndex().pivotIndex(new int[] {2, 1, -1})); }
    @Test void lastIndex() { assertEquals(2, new FindPivotIndex().pivotIndex(new int[] {-1, 1, 5})); }
}
