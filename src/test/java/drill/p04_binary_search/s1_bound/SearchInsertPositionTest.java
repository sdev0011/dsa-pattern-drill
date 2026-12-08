package drill.p04_binary_search.s1_bound;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class SearchInsertPositionTest {
    @Test void found() { assertEquals(2, new SearchInsertPosition().searchInsert(new int[] {1, 3, 5, 6}, 5)); }
    @Test void between() { assertEquals(1, new SearchInsertPosition().searchInsert(new int[] {1, 3, 5, 6}, 2)); }
    @Test void afterAll() { assertEquals(4, new SearchInsertPosition().searchInsert(new int[] {1, 3, 5, 6}, 7)); }
    @Test void beforeAll() { assertEquals(0, new SearchInsertPosition().searchInsert(new int[] {1, 3, 5, 6}, 0)); }
}
