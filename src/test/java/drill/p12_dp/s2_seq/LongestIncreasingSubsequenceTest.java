package drill.p12_dp.s2_seq;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class LongestIncreasingSubsequenceTest {
    @Test void example() { assertEquals(4, new LongestIncreasingSubsequence().lengthOfLIS(new int[] {10, 9, 2, 5, 3, 7, 101, 18})); }
    @Test void second() { assertEquals(4, new LongestIncreasingSubsequence().lengthOfLIS(new int[] {0, 1, 0, 3, 2, 3})); }
    @Test void strict() { assertEquals(1, new LongestIncreasingSubsequence().lengthOfLIS(new int[] {7, 7, 7, 7})); }
    @Test void large() {
        int[] a = new int[100_000];
        for (int i = 0; i < a.length; i++) a[i] = i % 1000;
        assertEquals(1000, new LongestIncreasingSubsequence().lengthOfLIS(a));
    }
}
