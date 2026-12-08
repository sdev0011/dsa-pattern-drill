package drill.p03_prefix.s1_hash;

import java.util.*;
import org.junit.jupiter.api.Test;
import drill.common.*;
import static org.junit.jupiter.api.Assertions.*;

class ContinuousSubarraySumTest {
    @Test void example() { assertTrue(new ContinuousSubarraySum().checkSubarraySum(new int[] {23, 2, 4, 6, 7}, 6)); }
    @Test void wholeArray() { assertTrue(new ContinuousSubarraySum().checkSubarraySum(new int[] {23, 2, 6, 4, 7}, 6)); }
    @Test void none() { assertFalse(new ContinuousSubarraySum().checkSubarraySum(new int[] {23, 2, 6, 4, 7}, 13)); }
    @Test void lengthOneDoesNotCount() { assertFalse(new ContinuousSubarraySum().checkSubarraySum(new int[] {0}, 1)); }
    @Test void twoZeros() { assertTrue(new ContinuousSubarraySum().checkSubarraySum(new int[] {5, 0, 0, 0}, 3)); }
}
