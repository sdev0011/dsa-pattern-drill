package drill.p01_two_pointers.s1_opposite;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class TwoSumIITest {
    @Test void example() { assertArrayEquals(new int[] {1, 2}, new TwoSumII().twoSum(new int[] {2, 7, 11, 15}, 9)); }
    @Test void skipsMiddle() { assertArrayEquals(new int[] {1, 3}, new TwoSumII().twoSum(new int[] {2, 3, 4}, 6)); }
    @Test void negatives() { assertArrayEquals(new int[] {1, 2}, new TwoSumII().twoSum(new int[] {-1, 0}, -1)); }
    @Test void duplicatesInside() { assertArrayEquals(new int[] {4, 5}, new TwoSumII().twoSum(new int[] {1, 2, 3, 4, 4, 9, 56, 90}, 8)); }
}
