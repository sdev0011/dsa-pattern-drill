package drill.p04_binary_search.s2_answer;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class SplitArrayLargestSumTest {
    @Test void example() { assertEquals(18, new SplitArrayLargestSum().splitArray(new int[] {7, 2, 5, 10, 8}, 2)); }
    @Test void second() { assertEquals(9, new SplitArrayLargestSum().splitArray(new int[] {1, 2, 3, 4, 5}, 2)); }
    @Test void eachAlone() { assertEquals(4, new SplitArrayLargestSum().splitArray(new int[] {1, 4, 4}, 3)); }
    @Test void onePart() { assertEquals(10, new SplitArrayLargestSum().splitArray(new int[] {1, 2, 3, 4}, 1)); }
}
