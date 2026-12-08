package drill.p07_monotonic.s2_hist;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class SumOfSubarrayRangesTest {
    @Test void example() { assertEquals(4, new SumOfSubarrayRanges().subArrayRanges(new int[] {1, 2, 3})); }
    @Test void duplicates() { assertEquals(4, new SumOfSubarrayRanges().subArrayRanges(new int[] {1, 3, 3})); }
    @Test void negatives() { assertEquals(59, new SumOfSubarrayRanges().subArrayRanges(new int[] {4, -2, -3, 4, 1})); }
    @Test void single() { assertEquals(0, new SumOfSubarrayRanges().subArrayRanges(new int[] {7})); }
}
